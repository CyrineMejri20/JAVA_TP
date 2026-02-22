package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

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

        Aquatic a = new Aquatic("glace");
        Terrestrial t = new Terrestrial(4);
        Dolphin d= new Dolphin("glace",20);
        Penguin p= new Penguin("glace",4);
        System.out.println(d.toString());
        System.out.println(p.toString());
        System.out.println(a.toString());
        System.out.println(t.toString());

        a.swim();
        d.swim();
        p.swim();
    }

}

