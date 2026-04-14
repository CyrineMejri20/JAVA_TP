import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe> {

    List<Employe> listEmp = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe employe) {
        listEmp.add(employe);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : listEmp) {
            if (e.getNom().equals(nom)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe employe) {
        return listEmp.contains(employe);
    }

    @Override
    public void supprimerEmploye(Employe employe) {
        listEmp.remove(employe);
    }

    @Override
    public void displayEmploye() {
        for (Employe e : listEmp) {
            System.out.println(e);
        }
    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(listEmp);
    }

    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        Collections.sort(listEmp, new ComparatorParDepartement().thenComparing(new ComparatorParGrade()).thenComparing(new ComparatorParNom()));
    }
}