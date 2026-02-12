public class Zoo {

    String name;
    String city;

    final int NBR_CAGES = 25;

    Animal[] animals;
    int animalCount;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        animals = new Animal[NBR_CAGES];
        animalCount = 0;
    }

    public boolean addAnimal(Animal animal) {

        if (animal == null) return false;

   
        if (isZooFull()) return false;

        if (searchAnimal(animal) != -1) {
            return false;
        }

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

        for (int i = 0; i < animalCount; i++) {
            if (animals[i].name.equals(animal.name)) {
                return i;
            }
        }

        return -1;
    }
    public boolean removeAnimal(Animal animal) {

        int index = searchAnimal(animal);

        if (index == -1) {
            return false;
        }

        // décalage
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }

        animals[animalCount - 1] = null;
        animalCount--;

        return true;
    }


    public static Zoo comparerZoo(Zoo z1, Zoo z2) {

        if (z1.animalCount > z2.animalCount)
            return z1;
        else
            return z2;
    }
    public boolean isZooFull() {
        return animalCount == NBR_CAGES;
    }

}


