package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class Main {

    public static void main(String[] args) {

        Zoo zoo1 = new Zoo("Friguia", "Sousse");
        Zoo zoo2 = new Zoo("Belvedere", "Tunis");

        Animal a1 = new Animal("Leo", "Felin", 5, true);
        Animal a2 = new Animal("Mimi", "Chat", 2, true);

        zoo1.addAnimal(a1);
        zoo1.addAnimal(a2);

        zoo1.displayAnimals();

        System.out.println("Zoo plein ? " + zoo1.isZooFull());

        Zoo bigger = Zoo.comparerZoo(zoo1, zoo2);
        System.out.println("Zoo avec plus d'animaux : " + bigger.getName());
    }
}

