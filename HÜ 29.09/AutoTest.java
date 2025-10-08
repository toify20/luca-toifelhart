import org.junit.*;
import static org.junit.Assert.*;

public class AutoTest {

    private Auto a;
    private Person max, anna, bob;

    @Before
    public void setUp() {
        a = new Auto(1200);
        max = new Person("Max", "m");
        anna = new Person("Anna", "w");
        bob = new Person("Bob", "m");
    }

    @Test
    public void einsteigenBestimmterPlatz_belegtSitz() {
        a.einsteigen(max, Auto.Platz.FAHRER);
        assertTrue(a.istAnBord(max));
    }

    @Test(expected = IllegalStateException.class)
    public void beifahrerDoppelt_wirftFehler() {
        a.einsteigen(anna, Auto.Platz.BEIFAHRER);
        a.einsteigen(bob, Auto.Platz.BEIFAHRER); // zweiter Beifahrer → Fehler
    }

    @Test
    @Test
public void gleichePersonZweimal_wirftFehler() {
    a.einsteigen(max, Auto.Platz.FAHRER);
    try {
        a.einsteigen(max, Auto.Platz.RUECKBANK);
        fail("Es hätte eine IllegalStateException geworfen werden müssen");
    } catch (IllegalStateException e) {
        // korrektes Verhalten – gleiche Person darf nicht zweimal einsteigen
    }
}