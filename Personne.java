
import java.util.*;
import java.time.LocalDate;


public class Personne 
{
    public String nom;
    public String prenom;
    public String sexe;
    public LocalDate dateNaissance;
    public LocalDate dateMort;
    public Homme pere;
    public Femme mere;
    public ArbreGenealogique arbreGenealogique;

    public Personne(String nomP, String prenomP, String sexeP, LocalDate dateN, LocalDate dateM,
    Homme pereP, Femme mereP, ArbreGenealogique arbreG) 
    {nom = nomP;
    prenom = prenomP;
    sexe = sexeP;
    dateNaissance = dateN;
    dateMort = dateM;
    pere = pereP;
    mere = mereP;
    arbreGenealogique = arbreG;
    }

    public Personne() {}

    public void ajouterPere(Homme h) 
    {if (pere == null) 
        {pere = h;
        if (!h.listEnfants.contains(this)) { h.listEnfants.add(this); }
        }
    }

    public void ajouterMere(Femme f) 
    {if (mere==null) 
        {mere =f;
       if (!f.listEnfants.contains(this)) { f.listEnfants.add(this); }
        }
    }

    public String getAncetres() 
    {String res = "Ancetres de "+prenom+ " " + nom + " :\n";
    String r = ancetresRecursif("  ");
    if (r.isEmpty()) 
      {res=res + "  Aucun ancetre connu.\n"; }
    else
    { res=res + r; }
    return res;
    }

    public String ancetresRecursif(String dec) 
    {
        String res = "";
        if (pere != null) 
        {res= res +dec+"- " + pere.prenom +" " + pere.nom + " (pere)\n";
        res= res+pere.ancetresRecursif(dec + "  ");
        }
        if (mere !=null) 
        {res =res+dec+"- " + mere.prenom+" " +mere.nom+ " (mere)\n";
       res= res+mere.ancetresRecursif(dec + "  ");
        }
        return res;
    }

    public String getFreresSoeurs() 
    {String res = "Freres et soeurs de " + prenom + " " + nom + " :\n";
    Vector<Personne> dejaVus = new Vector<Personne>();
    boolean trouve = false;
    if (pere != null) 
    {for (int i = 0; i < pere.listEnfants.size(); i++) 
        {Personne e = pere.listEnfants.get(i);
            if (e == this) 
            {continue; 
            }
            if (!dejaVus.contains(e)) 
            {if (mere != null && e.mere == mere) 
            {res= res+ "  - " +e.prenom+ " "+e.nom+ " (frere/soeur)\n"; }
            else 
            {res =res + "  - " +e.prenom + " " +e.nom+" (demi-frere cote pere)\n"; }
            dejaVus.add(e);
            trouve = true;
            }
        }
    }
        if (mere != null) 
        {for (int i = 0; i < mere.listEnfants.size(); i++)  
            {Personne e = mere.listEnfants.get(i);
            if (e == this) 
                {continue; 
                }
            if (!dejaVus.contains(e)) 
            {if (pere != null && e.pere == pere) { res = res + "  - " + e.prenom + " " + e.nom + " (frere/soeur)\n"; }
            else { res = res + "  - " + e.prenom + " " + e.nom + " (demi-frere cote mere)\n"; }
                dejaVus.add(e);
                trouve = true;
            }
            }
        }
        if (!trouve) 
        {res=res+ "  Aucun frere ou soeur.\n"; }
        return res;
    }
    public String getCousins() 
    {String res = "Cousins de " + prenom + " " + nom + " :\n";
    boolean trouve = false;
    if (pere != null) 
    {if (pere.pere != null) 
    { String r = getCousinsViaGrandPere(pere.pere, pere); 
        if (!r.isEmpty()) 
        { res = res + r; trouve = true; } 
    }

    if (pere.mere != null) 
    { String r = getCousinsViaGrandMere(pere.mere, pere);
         if (!r.isEmpty()) 
        { res = res + r; trouve = true; 
         } 
        }
    }
    if (mere != null) 
    {if (mere.pere != null) 
    { String r = getCousinsViaGrandPere(mere.pere, mere);
         if (!r.isEmpty())
         { res = res + r; trouve = true;
          } 
    
    }

    if (mere.mere != null) 
    { String r = getCousinsViaGrandMere(mere.mere, mere);
         if (!r.isEmpty()) 
        { res = res + r; trouve = true; 
        }
     }
    }

    if (!trouve) 
    { res = res + "  Aucun cousin.\n"; }
    return res;
    }

    private String getCousinsViaGrandPere(Homme grandPere, Personne parent) 
    {String res = "";
    for (int i = 0; i < grandPere.listEnfants.size(); i++) 
    {Personne ot = grandPere.listEnfants.get(i);
        if (ot == parent) 
        { continue; }
        if (ot instanceof Homme) 
        {Homme h = (Homme) ot;
            for (int j = 0; j < h.listEnfants.size(); j++) 
                { res = res + "  - " + h.listEnfants.get(j).prenom + " " + h.listEnfants.get(j).nom + "\n"; }
            } 
            else 
            {Femme f = (Femme) ot;
            for (int j = 0; j < f.listEnfants.size(); j++) 
                { res = res + "  - " + f.listEnfants.get(j).prenom + " " + f.listEnfants.get(j).nom + "\n"; }
            }
    }
        return res;
    }

    private String getCousinsViaGrandMere(Femme grandMere, Personne parent) 
    {String res = "";
    for (int i = 0; i < grandMere.listEnfants.size(); i++) 
     {Personne ot = grandMere.listEnfants.get(i);
        if (ot == parent) 
        { continue; 
        }
        if (ot instanceof Homme) 
        {Homme h = (Homme) ot;
            for (int j = 0; j < h.listEnfants.size(); j++) 
            { res = res + "  - " + h.listEnfants.get(j).prenom + " " + h.listEnfants.get(j).nom + "\n"; }
            } 
            else {
            Femme f = (Femme) ot;
            for (int j = 0; j < f.listEnfants.size(); j++) 
            { res = res + "  - " + f.listEnfants.get(j).prenom + " " + f.listEnfants.get(j).nom + "\n"; }
            }
        }
        return res;
    }
}