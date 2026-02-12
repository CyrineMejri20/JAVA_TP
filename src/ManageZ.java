public class ManageZ {
    public static void main(String[] args) {

        // instruction 5
       /* Animal lion = new Animal();
        lion.family = "Feline";
        lion.name = "Simba";
        lion.age = 5;
        lion.isMammal = true;

        // Création d’un zoo
        Zoo myZoo = new Zoo();
        myZoo.name = "My Zoo";
        myZoo.city = "Tunis";
        myZoo.nbrCages = 10;*/

        //instruction 6+7

        Animal lion = new Animal("Felidae", "Lion", 10, true);
        Animal tiger = new Animal("Felidae", "Tiger", 8, true);
        Animal snake = new Animal("Reptile", "Snake", 3, false);

        Animal[] animals = new Animal[25];
        animals[0] = lion;
        animals[1] = tiger;
        animals[2] = snake;

        Zoo myZoo = new Zoo("My Zoo", "Tunis", 10);

        //instruction 8
        myZoo.displayZoo();
        System.out.println(myZoo);
        System.out.println(myZoo.toString());

        //instruction 9
        System.out.println(myZoo);
        System.out.println(lion);


    }
}

