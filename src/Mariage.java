
import java.util.*;
import java.time.LocalDate;


public class Mariage 
{
    public Homme mari;
    public Femme femme;
    public LocalDate dateMariage;
    public Vector<Personne> listEnfants = new Vector<Personne>();

    public Mariage(Homme h, Femme f, LocalDate date) 
    {mari = h; 
    femme = f;
    dateMariage = date; 
    h.listMariages.add(this); 
    f.listMariages.add(this); }

    public void ajouterEnfant(Personne e) 
    {   if (listEnfants.contains(e)) 
        {return;}
        listEnfants.add(e);
        if (!mari.listEnfants.contains(e)) 
        {mari.listEnfants.add(e);
        }
        if (!femme.listEnfants.contains(e)) 
        {femme.listEnfants.add(e);
            
        }
        e.pere = mari; 
        e.mere = femme;
    }
}