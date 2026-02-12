import java.util.Scanner;

public class ZooManagement {

    public static void main(String[] args) {
        /* instruction 1
        int nbrCages=25;
        String zooName="My Zoo";

        System.out.println(zooName + " comporte " + nbrCages + " cages");
         */

        // instruction 2
        int nbrCages;
        String zooName;
        Scanner sc = new Scanner(System.in);

        System.out.print("Veuillez entrer le nom du zoo : ");
        zooName = sc.nextLine();
        while (zooName.isEmpty()) {
            System.out.print("Le nom du zoo ne doit pas être vide. Réessayez : ");
            zooName = sc.nextLine();
        }

        System.out.print("Veuillez entrer le nombre de cages : ");
        nbrCages = sc.nextInt();
        while (nbrCages <= 0) {
            System.out.print("Le nombre de cages doit être positif. Réessayez : ");
            nbrCages = sc.nextInt();
        }

        // Affichage des changements
        System.out.println(zooName + " comporte " + nbrCages + " cages");

        sc.close();
    }
}
