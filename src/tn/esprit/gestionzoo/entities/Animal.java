package tn.esprit.gestionzoo.entities;

public class Animal {

    private String name;
    private String family;
    private int age;
    private boolean isMammal;

    public Animal(String name, String family, int age, boolean isMammal) {

        this.name = name;
        this.family = family;

        // âge ne peut pas être négatif
        if (age >= 0)
            this.age = age;
        else
            this.age = 0;

        this.isMammal = isMammal;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getFamily() {
        return family;
    }

    public int getAge() {
        return age;
    }

    public boolean isMammal() {
        return isMammal;
    }

    public String toString() {
        return name + " - " + family + " - Age: " + age;
    }
}
