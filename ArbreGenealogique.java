import java.util.*;
import java.time.LocalDate;

public class ArbreGenealogique 
{
    public LocalDate dateCreation;
    public Vector<Personne> listMembres = new Vector<Personne>();
    public Vector<Mariage> listMariages = new Vector<Mariage>();

    public ArbreGenealogique(LocalDate dateC) 
    {dateCreation = dateC;}

    public void ajouter(Personne p) 
    {listMembres.add(p);}

    public Personne trouver(String prenom, String nom) 
    {
    for (int i = 0; i < listMembres.size(); i++) 
    {Personne p = listMembres.get(i);
    if (p.prenom.equalsIgnoreCase(prenom) && p.nom.equalsIgnoreCase(nom)) 
    {return p; 
    }}
    return null;
    }

    public void ajouterMariage(Homme h, Femme f, LocalDate date) 
    {Mariage m = new Mariage(h, f, date);
    listMariages.add(m);
    }

    public int ajouterConjoint(Personne p1, Personne p2, LocalDate date) 
    {
    for (int i = 0; i < listMariages.size(); i++) 
    {Mariage m = listMariages.get(i);
    if ((m.mari == p1 && m.femme == p2) || (m.mari == p2 && m.femme == p1)) 
    { return 1; 
     }}
    if (p1 instanceof Homme && p2 instanceof Femme) 
    {ajouterMariage((Homme) p1, (Femme) p2, date);
    return 0; 
}
    if (p1 instanceof Femme && p2 instanceof Homme) 
    { ajouterMariage((Homme) p2, (Femme) p1, date); 
        return 0; 
    }

    return 2;
    }

    public String verifierPersonne(String prenom, String nom, String sexe) 
    {
    if (prenom.isEmpty() || nom.isEmpty()) 
    {return "Prenom et nom obligatoires !";
     }
    for (int i = 0; i < prenom.length(); i++) 
    {char c = prenom.charAt(i);
    if (!Character.isLetter(c) && c != '-' && c != ' ') 
    { return "Prenom invalide !"; 
    } }
    for (int i = 0; i < nom.length(); i++) 
    {char c = nom.charAt(i);
    if (!Character.isLetter(c) && c != '-' && c != ' ') 
    {return "Nom invalide !"; }
    }
    if (!sexe.equalsIgnoreCase("H") && !sexe.equalsIgnoreCase("F")) 
    {return "Sexe invalide : H ou F !"; 
    }
    if (trouver(prenom, nom) != null) 
    { return prenom + " " + nom + " existe deja !"; 
    }
    return null;
    }

    public LocalDate convertirDate(String jour, String mois, String annee) 
    {if (jour.isEmpty() || mois.isEmpty() || annee.isEmpty()) 
    { return null; }
    int j = 0; int m = 0; int a = 0;
    for (int i = 0; i < jour.length(); i++) 
        {j = j * 10 + (jour.charAt(i) - '0'); 
        }
    for (int i = 0; i < mois.length(); i++) 
        {m = m * 10 + (mois.charAt(i) - '0'); 
        }
    for (int i = 0; i < annee.length(); i++) 
        {a = a * 10 + (annee.charAt(i) - '0'); 
        }
        if (a <= 0 || a > LocalDate.now().getYear())
         {return null; }
        if (m < 1 || m > 12) 
        {return null; 
        }
        int maxJour = 31;
        if (m == 4 || m == 6 || m == 9 || m == 11) 
        { maxJour = 30; 
        }
        if (m == 2) 
        {boolean bissextile = (a % 4 == 0 && a % 100 != 0) || (a % 400 == 0);
        if (bissextile) 
        { maxJour = 29;} 
        else { maxJour = 28;}
        }
        if (j < 1 || j > maxJour) 
        { return null; }
        return LocalDate.of(a, m, j);
    }

    public boolean estAncetre(Personne ancetre, Personne personne) 
    {
        if (personne == null) { 
        return false; }
        if (personne.pere == ancetre || personne.mere == ancetre) 
        { return true; 
        }
        if (estAncetre(ancetre, personne.pere))
         {return true; 
         }
        if (estAncetre(ancetre, personne.mere))
         {return true;
         }
        return false;
    }

    public String verifierLienAvantCreation(String typeLien, Personne courant, String sexe, LocalDate dateNaissance) 
    {
        if (typeLien.equals("pere")) 
        {
        if (!sexe.equalsIgnoreCase("H")) 
        { return "Le pere doit etre un homme !"; 
        }
        if (dateNaissance != null && courant.dateNaissance != null) 
        { if (!dateNaissance.isBefore(courant.dateNaissance)) 
            { return "Le pere doit etre ne avant l'enfant !"; }
        }
        }
        if (typeLien.equals("mere")) 
        {if (!sexe.equalsIgnoreCase("F")) 
            {return "La mere doit etre une femme !"; }
        if (dateNaissance != null && courant.dateNaissance != null) 
        { if (!dateNaissance.isBefore(courant.dateNaissance)) 
            {return "La mere doit etre nee avant l'enfant !"; } }
        }
        if (typeLien.equals("enfant")) 
        {if (dateNaissance != null && courant.dateNaissance != null) 
            { if (!courant.dateNaissance.isBefore(dateNaissance)) 
            {return "Le parent doit etre ne avant l'enfant !"; } }
        }
        if (typeLien.equals("conjoint")) 
        {if (courant.sexe.equalsIgnoreCase(sexe)) 
        { return "Impossible : meme sexe !"; }
        }
        return null;
    }

    public String verifierLienParent(Personne courant, Personne candidat, String typeLien) 
    {
        if (courant == candidat) 
        {return "Impossible : meme personne !"; }
        if (typeLien.equals("pere") && !(candidat instanceof Homme)) 
        {return "Le pere doit etre un homme !"; 
        }
        if (typeLien.equals("mere") && !(candidat instanceof Femme)) 
        {return "La mere doit etre une femme !"; 
        }
        if (estAncetre(courant, candidat)) 
        {return "Boucle genealogique impossible !"; 
        }
        if (courant.dateNaissance != null && candidat.dateNaissance != null) 
        { if (!candidat.dateNaissance.isBefore(courant.dateNaissance)) 
        {return "Le parent doit etre ne avant l'enfant !"; } 
        }
        return null;
    }

    public String verifierLienEnfant(Personne courant, Personne enfant) 
    {if (courant == enfant) 
    {return "Impossible : meme personne !"; }
    if (estAncetre(enfant, courant)) 
    {return "Boucle genealogique impossible !"; }
    if (courant.dateNaissance != null && enfant.dateNaissance != null) 
    { if (!courant.dateNaissance.isBefore(enfant.dateNaissance))
         { return "Le parent doit etre ne avant l'enfant !"; } 
    }
    return null;
    }

    public String verifierLienConjoint(Personne courant, Personne conjoint) 
    {if (courant == conjoint) 
    {return "Impossible : meme personne !"; }
    return null;
    }

    public String ajouterEnfantAvecChoix(Personne parent, Personne enfant, int indexMariage) 
    {if (parent instanceof Homme) 
        {Homme h = (Homme) parent;
        if (h.listMariages.size() == 0) 
        {h.ajouterEnfantSansMariage(enfant); }
        else if (h.listMariages.size() == 1) 
        {h.ajouterEnfantViaMariage(enfant, 0);
        }
        else { h.ajouterEnfantViaMariage(enfant, indexMariage);
        }
        } 
        else 
        {Femme f = (Femme) parent;
        if (f.listMariages.size() == 0) 
        {f.ajouterEnfantSansMariage(enfant);
        }
        else if (f.listMariages.size() == 1) {
        f.ajouterEnfantViaMariage(enfant, 0); 
        }
        else {f.ajouterEnfantViaMariage(enfant, indexMariage); 
        }
        }
        return null;
    }

    public Vector<String> getNomsConjoints(Personne parent) 
    {
        Vector<String> noms = new Vector<String>();
        if (parent instanceof Homme) 
        {Homme h = (Homme) parent;
        for (int i = 0; i < h.listMariages.size(); i++) 
        {noms.add(h.listMariages.get(i).femme.prenom + " " + h.listMariages.get(i).femme.nom); }
        } 
        else 
        {Femme f = (Femme) parent;
        for (int i = 0; i < f.listMariages.size(); i++) 
        {noms.add(f.listMariages.get(i).mari.prenom + " " + f.listMariages.get(i).mari.nom); }
        }
        return noms;
    }

    public String getLiensPersonne(Personne p) 
    {
        if (p == null) 
        {return ""; 
        }
        String texte = "Liens de " +p.prenom + " " + p.nom + " :\n\n";
        if (p.pere != null) 
        {texte = texte + "Pere : " +p.pere.prenom + " " + p.pere.nom + "\n"; 
        }
        if (p.mere != null) 
         {texte = texte + "Mere : " + p.mere.prenom + " " +p.mere.nom + "\n"; }
        Vector<Mariage> mariages = new Vector<Mariage>();
        if (p instanceof Homme) 
        {mariages = ((Homme) p).listMariages; 
        }
        if (p instanceof Femme) 
        {mariages = ((Femme) p).listMariages; 
        }
        for (int i = 0; i < mariages.size(); i++) 
        {
            Mariage m = mariages.get(i);
            if (m.mari == p) 
            { texte = texte + "Conjoint : " + m.femme.prenom+ " " + m.femme.nom; 
            }
            else { 
            texte=texte + "Conjoint : " + m.mari.prenom + " " + m.mari.nom; 
            }
            if (m.dateMariage != null) 
            {texte = texte + " (marie le " + m.dateMariage + ")"; 
            }
            else {texte = texte + " (union libre)"; 
            }
            texte = texte + "\n";
        }
        Vector<Personne> enfants = new Vector<Personne>();
        if (p instanceof Homme) 
        {enfants = ((Homme) p).listEnfants; 
        }
        if (p instanceof Femme) 
        {enfants = ((Femme) p).listEnfants; 
        }
        for (int i = 0; i < enfants.size(); i++) 
        {texte = texte + "Enfant : " + enfants.get(i).prenom + " " + enfants.get(i).nom + "\n"; }
        return texte;
    }

    public String getNomsMembres() 
    {String res = "";
    for (int i = 0; i < listMembres.size(); i++) 
    {res = res + listMembres.get(i).prenom + " " + listMembres.get(i).nom + "\n"; 
    }
    return res;
    }

    public String getSexeOppose(Personne p) 
    {if (p instanceof Homme) {
    return "F"; }
    return "H";
    }

    public String getArbre() 
    {
        String res = "ARBRE GENEALOGIQUE\ncree le " + dateCreation + "\n" + listMembres.size() + " membres\n\n";
        for (int i = 0; i < listMembres.size(); i++) 
        {Personne p = listMembres.get(i);
        if (p.pere == null && p.mere == null) 
        {res = res + getSousArbre(p, 0); 
        }
        }
        return res;
    }

    public String getSousArbre(Personne p, int niveau) 
    {
        String dec = "";
        for (int i = 0; i <niveau; i++) { 
        dec = dec + "   "; }
        String res =dec + "- " +p.prenom + " " + p.nom;
        if (p.dateNaissance != null) 
        {res = res +" (ne le " + p.dateNaissance + ")"; }
        if (p.dateMort != null) 
        {res = res +" (mort le " + p.dateMort + ")";
        }
        res = res + "\n";
        Vector<Personne> enfants = new Vector<Personne>();
        if (p instanceof Homme) 
        {enfants = ((Homme) p).listEnfants; 
        }
        if (p instanceof Femme) 
        {enfants = ((Femme) p).listEnfants; 
        }
        for (int i = 0; i < enfants.size(); i++) 
        {res = res + getSousArbre(enfants.get(i), niveau + 1);
        }
        return res;
    }

    public String getLienParente(Personne p1, Personne p2) 
    {
        if (p1 == p2) 
        {return "C'est la meme personne."; 
        }
        Vector<Personne> file = new Vector<Personne>();
        Vector<String> chemins = new Vector<String>();
        Vector<Personne> visites = new Vector<Personne>();
        file.add(p1); 
        chemins.add(""); 
        visites.add(p1);
        while (file.size() > 0) 
        {
            Personne courant = file.get(0);
            String chemin = chemins.get(0);
            file.remove(0); 
            chemins.remove(0);
            if (courant.pere != null && !visites.contains(courant.pere)) 
            {String nc = chemin + "pere,";
                if (courant.pere == p2) 
                {return traduireChemin(nc, p1, p2); 
                }
                file.add(courant.pere); 
                chemins.add(nc); 
                visites.add(courant.pere);
            }
            if (courant.mere != null && !visites.contains(courant.mere)) 
            {String nc = chemin + "mere,";
            if (courant.mere == p2) 
            {return traduireChemin(nc, p1, p2); 
            }
            file.add(courant.mere); 
            chemins.add(nc); 
            visites.add(courant.mere);
            }
            Vector<Personne> enfants = new Vector<Personne>();
            if (courant instanceof Homme) 
            {enfants = ((Homme) courant).listEnfants; 
            }
            if (courant instanceof Femme) 
            {enfants = ((Femme) courant).listEnfants;
             }
            for (int i = 0; i < enfants.size(); i++) 
            {Personne ef = enfants.get(i);
            if (!visites.contains(ef)) 
            {String nc = chemin + "enfant,";
            if (ef == p2) 
            {return traduireChemin(nc, p1, p2); 
            }
            file.add(ef); 
            chemins.add(nc); 
            visites.add(ef);
            }
            }
            Vector<Mariage> mariages = new Vector<Mariage>();
            if (courant instanceof Homme) {
            mariages = ((Homme) courant).listMariages; }
            if (courant instanceof Femme) 
            { mariages = ((Femme) courant).listMariages; 
            }
            for (int i = 0; i < mariages.size(); i++) 
            {Mariage m = mariages.get(i);
           Personne conj = (m.mari == courant) ? m.femme : m.mari;
            if (!visites.contains(conj)) 
            {String nc = chemin + "conjoint,";
            if (conj == p2) 
            {return traduireChemin(nc, p1, p2); 
            }
            file.add(conj); 
            chemins.add(nc); 
            visites.add(conj);
        }
            }
        }
        return "Aucun lien trouve entre " + p1.prenom + " et " + p2.prenom + ".";
    }

    public String traduireChemin(String chemin, Personne p1, Personne p2) 
    {
        boolean estH = p2.sexe.equalsIgnoreCase("H");
        String[] etapes = chemin.split(",");
        int nbM = 0; int nbD = 0; int nbC = 0;
        for (int i = 0; i < etapes.length; i++) 
        {if (etapes[i].equals("pere") || etapes[i].equals("mere")) 
        {nbM++; 
        }
        if (etapes[i].equals("enfant")) 
        {nbD++; 
        }
        if (etapes[i].equals("conjoint")) 
        {nbC++; }
        }
        if (nbC == 1 && nbM == 0 && nbD == 0) 
        {return estH ? p2.prenom+" "+p2.nom+" est l'epoux de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est l'epouse de "+p1.prenom+" "+p1.nom+"."; }
        if (nbM == 1 && nbD == 0 && nbC == 0) 
        {return estH ? p2.prenom+" "+p2.nom+" est le pere de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la mere de "+p1.prenom+" "+p1.nom+"."; }
        if (nbD == 1 && nbM == 0 && nbC == 0) 
        {return estH ? p2.prenom+" "+p2.nom+" est le fils de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la fille de "+p1.prenom+" "+p1.nom+"."; }
        if (nbM == 1 && nbD == 1 && nbC == 0) 
        {return estH ? p2.prenom+" "+p2.nom+" est le frere de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la soeur de "+p1.prenom+" "+p1.nom+"."; }
        if (nbM == 1 && nbC == 1 && nbD == 0) 
        {return estH ? p2.prenom+" "+p2.nom+" est le beau-pere de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la belle-mere de "+p1.prenom+" "+p1.nom+"."; }
        if (nbD == 1 && nbC == 1 && nbM == 0) 
        {return estH ? p2.prenom+" "+p2.nom+" est le beau-fils de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la belle-fille de "+p1.prenom+" "+p1.nom+"."; }
        if (nbM == 2 && nbD == 1 && nbC == 0) 
        {return estH ? p2.prenom+" "+p2.nom+" est l'oncle de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la tante de "+p1.prenom+" "+p1.nom+"."; }
        if (nbM == 1 && nbD == 2 && nbC == 0) 
        {return estH ? p2.prenom+" "+p2.nom+" est le neveu de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la niece de "+p1.prenom+" "+p1.nom+"."; }
        if (nbD == 0 && nbC == 0) 
        {if (nbM == 2) 
        {return estH ? p2.prenom+" "+p2.nom+" est le grand-pere de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la grand-mere de "+p1.prenom+" "+p1.nom+"."; }
        String ar = construireArriere(nbM - 2);
        return estH ? p2.prenom+" "+p2.nom+" est le "+ar+"grand-pere de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la "+ar+"grand-mere de "+p1.prenom+" "+p1.nom+".";
        }
        if (nbM == 0 && nbC == 0) 
        {if (nbD == 2) 
            {return estH ? p2.prenom+" "+p2.nom+" est le petit-fils de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la petite-fille de "+p1.prenom+" "+p1.nom+"."; }
            String ar = construireArriere(nbD - 2);
            return estH ? p2.prenom+" "+p2.nom+" est le "+ar+"petit-fils de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la "+ar+"petite-fille de "+p1.prenom+" "+p1.nom+".";
        }
        if (nbC == 0) 
        {int degre = nbM - 1;
        if (nbD - 1 > degre)
        {degre = nbD - 1; 
        }
        int el = nbM - nbD;
        if (el < 0) 
        {el = el * -1; 
        }
        if (el == 0) 
        {return estH ? p2.prenom+" "+p2.nom+" est le cousin au "+degre+"e degre de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la cousine au "+degre+"e degre de "+p1.prenom+" "+p1.nom+"."; }
        return estH ? p2.prenom+" "+p2.nom+" est le cousin au "+degre+"e degre, "+el+" fois eloigne de "+p1.prenom+" "+p1.nom+"." : p2.prenom+" "+p2.nom+" est la cousine au "+degre+"e degre, "+el+" fois eloignee de "+p1.prenom+" "+p1.nom+".";
        }
        return "Lien complexe entre " + p1.prenom + " " + p1.nom + " et " + p2.prenom + " " + p2.nom + ".";
    }

    public String construireArriere(int nb) 
    {String res = "";
    for (int i = 0; i < nb; i++) 
    {res = res + "arriere-"; 
    }
    return res;
    }
}