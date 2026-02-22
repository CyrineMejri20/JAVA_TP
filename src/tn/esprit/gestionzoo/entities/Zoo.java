package tn.esprit.gestionzoo.entities;

public class Zoo {

    private String name;
    private String city;

    private final int NBR_CAGES = 25;

    private Animal[] animals;
    private int animalCount;

    public Zoo(String name, String city) {

        // nom ne doit pas être vide
        if (name != null && !name.isEmpty())
            this.name = name;
        else
            this.name = "Zoo inconnu";

        this.city = city;

        animals = new Animal[NBR_CAGES];
        animalCount = 0;
    }

    // Getter pour name (utilisé dans Main)
    public String getName() {
        return name;
    }

    public boolean addAnimal(Animal animal) {

        if (animal == null)
            return false;

        // Instruction 17 → utilisation de isZooFull()
        if (isZooFull())
            return false;

        if (searchAnimal(animal) != -1)
            return false;

        animals[animalCount] = animal;
        animalCount++;

        return true;
    }

    public void displayAnimals() {

        if (animalCount == 0) {
            System.out.println("Zoo vide");
            return;
        }

        for (int i = 0; i < animalCount; i++) {
            System.out.println(animals[i]);
        }
    }

    public int searchAnimal(Animal animal) {

        if (animal == null)
            return -1;

        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {

        int index = searchAnimal(animal);

        if (index == -1)
            return false;

        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }

        animals[animalCount - 1] = null;
        animalCount--;

        return true;
    }

    public boolean isZooFull() {
        return animalCount >= NBR_CAGES;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {

        if (z1.animalCount > z2.animalCount)
            return z1;
        else
            return z2;
    }
}


