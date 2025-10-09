public class Auto {
    public enum Platz { FAHRER, BEIFAHRER, RUECKBANK }

    private final int eigengewicht;  // kg
    private Person fahrer, beifahrer, rueckbank;

    public Auto(int eigengewicht) {
        if (eigengewicht < 600 || eigengewicht > 3000)
            throw new IllegalArgumentException("Gewicht 600–3000 kg");
        this.eigengewicht = eigengewicht;
    }

    // Einsteigen: nächster freier Platz
    public void einsteigen(Person p) {
        if (p == null) throw new IllegalArgumentException("Person null");
        if (istAnBord(p)) throw new IllegalStateException("Person bereits im Auto");
        if (fahrer == null)    { fahrer = p; return; }
        if (beifahrer == null) { beifahrer = p; return; }
        if (rueckbank == null) { rueckbank = p; return; }
        throw new IllegalStateException("Auto voll");
    }

    // Einsteigen: bestimmter Platz
    public void einsteigen(Person p, Platz pl) {
        if (p == null || pl == null)
            throw new IllegalArgumentException("Person oder Platz ist null");
        if (istAnBord(p))
            throw new IllegalStateException("Person bereits im Auto");

        switch (pl) {
            case FAHRER:
                if (fahrer != null) throw new IllegalStateException("Fahrerplatz belegt");
                fahrer = p; break;
            case BEIFAHRER:
                if (beifahrer != null) throw new IllegalStateException("Beifahrerplatz belegt");
                beifahrer = p; break;
            case RUECKBANK:
                if (rueckbank != null) throw new IllegalStateException("Rueckbank belegt");
                rueckbank = p; break;
            default:
                throw new IllegalArgumentException("Unbekannter Platz");
        }
    }

    // Aussteigen: nach Person (Referenz)
    public void aussteigen(Person p) {
        if (p == null) throw new IllegalArgumentException("Person null");
        if (fahrer == p)    { fahrer = null; return; }
        if (beifahrer == p) { beifahrer = null; return; }
        if (rueckbank == p) { rueckbank = null; return; }
        throw new IllegalStateException("Person nicht im Auto");
    }

    // Aussteigen: nach Platz (liefert Person zurück)
    public Person aussteigen(Platz pl) {
        if (pl == null) throw new IllegalArgumentException("Platz null");
        switch (pl) {
            case FAHRER: {
                if (fahrer == null) throw new IllegalStateException("Fahrer leer");
                Person f = fahrer; fahrer = null; return f;
            }
            case BEIFAHRER: {
                if (beifahrer == null) throw new IllegalStateException("Beifahrer leer");
                Person b = beifahrer; beifahrer = null; return b;
            }
            case RUECKBANK: {
                if (rueckbank == null) throw new IllegalStateException("Rueckbank leer");
                Person r = rueckbank; rueckbank = null; return r;
            }
            default:
                throw new IllegalArgumentException("Unbekannter Platz");
        }
    }

    // Hilfen
    public boolean istAnBord(Person p) {
        return p != null && (p == fahrer || p == beifahrer || p == rueckbank);
    }
    public int getEigengewicht() { return eigengewicht; }

    @Override
    public String toString() {
        return "Auto " + eigengewicht + " kg | Fahrer: " + fahrer
                + ", Beifahrer: " + beifahrer + ", Rueckbank: " + rueckbank;
    }
}
