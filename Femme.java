
import java.util.*;
import java.time.LocalDate;

public class Femme extends Personne 
{
    public Vector<Mariage> listMariages = new Vector<Mariage>();
    public Vector<Personne> listEnfants = new Vector<Personne>();
    public Femme(String nomP, String prenomP, String sexeP, LocalDate dateN, LocalDate dateM,
    Homme pereP, Femme mereP, ArbreGenealogique arbreG) 
    { super(nomP, prenomP, sexeP, dateN, dateM, pereP, mereP, arbreG); }

    public Femme() {}

    public void ajouterEnfantSansMariage(Personne enfant) 
    { enfant.mere = this; 
    listEnfants.add(enfant); 
    }

    public void ajouterEnfantViaMariage(Personne enfant, int indexMariage) 
    { listMariages.get(indexMariage).ajouterEnfant(enfant); }
}