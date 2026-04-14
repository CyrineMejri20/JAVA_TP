import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {

    List <Employe> listEmp= new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe employe) {
        listEmp.add(employe);

    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (int i=0; i< listEmp.size(); i++){
            if(listEmp.get(i).getNom().equals(nom)){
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
        System.out.println(listEmp);

    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(listEmp);
    }

    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        Collections.sort(listEmp,new ComparatorParDepartement().thenComparing(new ComparatorParGrade()).thenComparing(new ComparatorParNom()));
    }

    @Override
    public List<Employe> rechercherParDepartement(String nomDepartement) {
        List<Employe> resultat = new ArrayList<>();

        for (Employe e : listEmp) {
            if (e.getNomDepartement().equals(nomDepartement)) {
                resultat.add(e);
            }
        }

        return resultat;
    }
}
