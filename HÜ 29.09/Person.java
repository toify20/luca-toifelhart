public class Person {
    private final String name;
    private final String gender; // "m" für Mann, "w" für Frau

    public Person(String name, String gender) {
        if (name == null || gender == null)
            throw new IllegalArgumentException("Name/Gender null");
        if (!gender.equals("m") && !gender.equals("w"))
            throw new IllegalArgumentException("Gender muss 'm' oder 'w' sein");
        this.name = name;
        this.gender = gender;
    }

    public String getName()   { return name; }
    public String getGender() { return gender; }

    @Override
    public String toString() {
        return name + " (" + (gender.equals("m") ? "Mann" : "Frau") + ")";
    }
}
