import java.util.List;

public class Main {
    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(3, "Ali", "Sami", "Informatique", 2);
        Employe e2 = new Employe(1, "Mouna", "Amira", "RH", 1);
        Employe e3 = new Employe(5, "Khaled", "Youssef", "Informatique", 1);
        Employe e4 = new Employe(2, "Sarra", "Med", "Finance", 3);
        Employe e5 = new Employe(4, "Aymen", "Hela", "Informatique", 1);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);
        societe.ajouterEmploye(e4);
        societe.ajouterEmploye(e5);

        System.out.println("=== Affichage des employes ===");
        societe.displayEmploye();

        System.out.println("\n=== Recherche par nom ===");
        System.out.println(societe.rechercherEmploye("Ali"));

        System.out.println("\n=== Recherche par objet ===");
        System.out.println(societe.rechercherEmploye(e3));

        System.out.println("\n=== Tri par id ===");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n=== Tri par departement puis grade puis nom ===");
        societe.trierEmployeParNomDepartementEtGrade();
        societe.displayEmploye();

        System.out.println("\n=== Recherche par departement ===");
        List<Employe> liste = societe.rechercherParDepartement("Informatique");
        for (Employe e : liste) {
            System.out.println(e);
        }

        System.out.println("\n=== Suppression ===");
        societe.supprimerEmploye(e2);
        societe.displayEmploye();
    }
}