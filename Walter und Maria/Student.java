public class Student {
    private String name;
    private float kg;
    private int cm;
    private char gender;

    public Student() {
        this("Walter", 70f, 170, 'm');
    }

    public Student(String name, float kg, int cm, char gender) {
        setName(name); setKg(kg); setCm(cm); setGender(gender);
    }

    public void setName(String name) {
        if (name.length() < 3 || name.length() > 50)
            throw new IllegalArgumentException("Name 3-50 Zeichen!");
        this.name = name;
    }
    public void setKg(float kg) { this.kg = kg; }
    public void setCm(int cm) { this.cm = cm; }
    public void setGender(char g) {
        g = Character.toLowerCase(g);
        if (g!='m' && g!='f') throw new IllegalArgumentException("Nur m/f!");
        this.gender = g;
    }

    public float bmi() {
        float m = cm/100f;
        return kg/(m*m);
    }
    public String kategorie() {
        float b=bmi();
        if (b<18.5) return "Untergewicht";
        if (b<25)   return "Normalgewicht";
        if (b<30)   return "Übergewicht";
        return "Adipositas";
    }
    public String geschlecht() {
        return (gender=='m') ? "männlich" : "weiblich";
    }

    public String toString() {
        return "Name: "+name+" ("+geschlecht()+"), "
             +kg+"kg, "+cm+"cm ("+kategorie()+")";
    }
}
