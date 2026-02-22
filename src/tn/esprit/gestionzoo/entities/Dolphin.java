package tn.esprit.gestionzoo.entities;

public class Dolphin extends Aquatic {
    protected float swimmingSepeed;
    public Dolphin(){}
    public Dolphin(String habitat, float swimmingSepeed){
        super(habitat);
        this.swimmingSepeed = swimmingSepeed ;
    }

    @Override
    public String toString() {
        return "Dolphin{" +
                "habitat="+ habitat +" , "+
                "swimmingSepeed=" + swimmingSepeed +
                '}';
    }


    @Override
    public void swim() {
        System.out.println("This dolphin is swimming.");
    }

}
