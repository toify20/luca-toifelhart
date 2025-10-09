import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AutoTest {

    private Auto a;
    private Person max, anna, bob, cara;

    @BeforeEach
    void setup() {
        a = new Auto(1200);
        max  = new Person("Max",  "m");
        anna = new Person("Anna", "w");
        bob  = new Person("Bob",  "m");
        cara = new Person("Cara", "w");
    }

    // --- Tests zu einsteigen(Person, Platz) ---

    @Test
    void fahrerBelegen_ok() {
        a.einsteigen(max, Auto.Platz.FAHRER);
        assertTrue(a.istAnBord(max));
    }

    @Test
    void beifahrerDoppelt_wirftFehler() {
        a.einsteigen(anna, Auto.Platz.BEIFAHRER);
        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> a.einsteigen(bob, Auto.Platz.BEIFAHRER)
        );
        assertEquals("Beifahrerplatz belegt", ex.getMessage());
    }

    @Test
    void gleichePersonZweimal_wirftFehler() {
        a.einsteigen(max, Auto.Platz.FAHRER);
        assertThrows(IllegalStateException.class,
                () -> a.einsteigen(max, Auto.Platz.RUECKBANK));
    }

    // --- Tests zu einsteigen(Person) (nächster freier Platz) ---

    @Test
    void einsteigenNaechsterFreierPlatz_reihenfolgeFahrer_Beifahrer_Rueckbank() {
        a.einsteigen(max);   // Fahrer
        a.einsteigen(anna);  // Beifahrer
        a.einsteigen(bob);   // Rueckbank

        // prüfen über aussteigen(Platz)
        assertSame(max,  a.aussteigen(Auto.Platz.FAHRER));
        assertSame(anna, a.aussteigen(Auto.Platz.BEIFAHRER));
        assertSame(bob,  a.aussteigen(Auto.Platz.RUECKBANK));
    }

    @Test
    void autoVoll_wirftFehler() {
        a.einsteigen(max);
        a.einsteigen(anna);
        a.einsteigen(bob);
        assertThrows(IllegalStateException.class,
                () -> a.einsteigen(cara));
    }

    // --- Tests zu aussteigen(Person) und aussteigen(Platz) ---

    @Test
    void aussteigenNachPerson_entferntPerson() {
        a.einsteigen(anna, Auto.Platz.RUECKBANK);
        a.aussteigen(anna);
        assertFalse(a.istAnBord(anna));
    }

    @Test
    void aussteigenNachPlatz_gibtRichtigePersonZurueck() {
        a.einsteigen(max, Auto.Platz.FAHRER);
        Person p = a.aussteigen(Auto.Platz.FAHRER);
        assertSame(max, p);
        assertFalse(a.istAnBord(max));
    }

    @Test
    void aussteigenLeererSitz_wirftFehler() {
        assertThrows(IllegalStateException.class,
                () -> a.aussteigen(Auto.Platz.RUECKBANK));
    }

    // --- Tests zu Nullargumenten und IllegalArgumentException ---

    @Test
    void nullArgumente_wirftIllegalArgument() {
        assertThrows(IllegalArgumentException.class,
                () -> a.einsteigen(null, Auto.Platz.FAHRER));
        assertThrows(IllegalArgumentException.class,
                () -> a.einsteigen(max, null));
        assertThrows(IllegalArgumentException.class,
                () -> a.einsteigen((Person) null));
        assertThrows(IllegalArgumentException.class,
                () -> a.aussteigen((Person) null));
        assertThrows(IllegalArgumentException.class,
                () -> a.aussteigen((Auto.Platz) null));
    }

    // --- Sonstige Tests ---

    @Test
    void toString_nichtNullUndKorrekt() {
        a.einsteigen(max, Auto.Platz.FAHRER);
        String s = a.toString();
        assertNotNull(s);
        assertTrue(s.contains("Fahrer:"));
    }
}
