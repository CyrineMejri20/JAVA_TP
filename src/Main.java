public class Main {
    public static void main(String[] args) {


        Zoo zoo1 = new Zoo("Friguia", "Sousse");
        Animal a1 = new Animal("Leo", "Felin", 5, true);
        Animal a2 = new Animal("Mimi", "Chat", 2, true);
        Animal a3 = new Animal("Koko", "Singe", 4, true);

        zoo1.addAnimal(a1);
        zoo1.addAnimal(a2);
        zoo1.addAnimal(a3);


        // Essayer d’ajouter plus que la capacite max

        for (int i = 0; i < 30; i++) {
            boolean ok = zoo1.addAnimal(new Animal("Animal" + i, "Famille", 1, false));
            if (!ok) {
                System.out.println("Echec d'ajout Animal" + i + " : Zoo plein");
            }
        }

        System.out.println("Zoo plein ? " + zoo1.isZooFull());
        System.out.println();

        //Affichage
        zoo1.displayAnimals();
        System.out.println();

        // Recherche de Leo (deja ajouté)
        int indexLeo = zoo1.searchAnimal(a1);
        System.out.println("Recherche Leo indice : " + indexLeo);

        // Animal identique mais nouv objet
        Animal a1Copy = new Animal("Leo", "Felin", 10, true);
        int indexLeoCopy = zoo1.searchAnimal(a1Copy);
        System.out.println("Recherche Leo (copie) indice : " + indexLeoCopy);

        System.out.println("Remarque: même si c'est un autre objet, il est trouvé car on compare par NOM.\n");


        // Test unicité: essayer d’ajouter Leo encore une fois (copie)
        boolean addDuplicate = zoo1.addAnimal(a1Copy);
        System.out.println("Ajout de 'Leo' (copie)  " + addDuplicate );

        // Test capacité: essayer d’ajouter quand zoo plein
        boolean addWhenFull = zoo1.addAnimal(new Animal("Extra", "Test", 1, false));
        System.out.println("Ajout quand zoo plein  " + addWhenFull );
        System.out.println();


        // Suppression
        System.out.println("Suppression Mimi :" + zoo1.removeAnimal(a2));
        System.out.println("Suppression Mimi (encore) :" + zoo1.removeAnimal(a2));

        System.out.println("\nAffichage après suppression :");
        zoo1.displayAnimals();
        System.out.println();

        //comparerZoo + tests avec plusieurs zoos
        Zoo zoo2 = new Zoo("Belvedere", "Tunis");
        zoo2.addAnimal(new Animal("Tigrou", "Felin", 3, true));
        zoo2.addAnimal(new Animal("Rex", "Chien", 6, true));

        System.out.println("Zoo1 : " + zoo1.name + " = " + zoo1.animalCount + " animaux");
        System.out.println("Zoo2 : " + zoo2.name + " = " + zoo2.animalCount + " animaux");

        Zoo bigger = Zoo.comparerZoo(zoo1, zoo2);
        System.out.println("Zoo avec le plus d'animaux est  " + bigger.name);


    }
}
