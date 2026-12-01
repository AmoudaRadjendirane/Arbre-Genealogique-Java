
import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.*;

public class ControleurSaisie implements ActionListener 
{
    ArbreGenealogique arbre;
    VueSaisie vue;
    VuePrincipale vuePrincipale;
    Personne personneEnAttente = null;
    public ControleurSaisie(ArbreGenealogique a, VueSaisie v, VuePrincipale vp) 
    {arbre = a; 
    vue = v; 
    vuePrincipale = vp; 
    }

    public void actionPerformed(ActionEvent e) 
    {if (e.getSource() == vue.listePersonnes) 
        {int index = vue.listePersonnes.getSelectedIndex();
        if (index >= 0 && index < arbre.listMembres.size()) 
            {vue.personneCourante = arbre.listMembres.get(index);
            vue.afficherLiens();
            }
        }
        if (e.getSource() == vue.btnAjouterPersonne) 
        {personneEnAttente = null;
        vue.modeFormulaire = "personne";
        vue.labTitreFormulaire.setText("Nouvelle personne :");
        vue.afficherFormulairePersonne("");
        }
        if (e.getSource() == vue.btnAjouterPere) 
        {if (vue.personneCourante == null) 
            { vue.labErreur.setText("Selectionnez une personne !"); 
        return; 
            }
        if (vue.personneCourante.pere != null) 
        { vue.labErreur.setText("Déja un père !"); 
        return; 
        }
        personneEnAttente = null;
        demanderExistantOuNouveau("père", "H");
        }
        if (e.getSource() == vue.btnAjouterMere) 
        {if (vue.personneCourante == null) 
            { vue.labErreur.setText("Selectionnez une personne !");
             return;
             }
        if (vue.personneCourante.mere != null) 
        { vue.labErreur.setText("Déja une mère !"); 
            return; 
        
        }
        personneEnAttente = null;
        demanderExistantOuNouveau("mère", "F");
        }
        if (e.getSource() == vue.btnAjouterConjoint) 
        {
        if (vue.personneCourante == null) 
        { vue.labErreur.setText("Selectionnez une personne !"); 
        return;    
        }
        personneEnAttente = null;
        demanderExistantOuNouveau("conjoint", "");
        }
        if (e.getSource() == vue.btnAjouterEnfant) 
        {if (vue.personneCourante == null) 
        { vue.labErreur.setText("Selectionnez une personne !"); 
        return; 
        }
        personneEnAttente = null;
        demanderExistantOuNouveau("enfant", "");
        }
        if (e.getSource() == vue.btnQuitter) 
        { vue.setVisible(false); vuePrincipale.setVisible(true); }
        if (e.getSource() == vue.btnValider) { valider(); }
    }
    public void demanderExistantOuNouveau(String typeLien, String sexeAuto) 
    {if (arbre.listMembres.size() == 0) 
        {vue.modeFormulaire = typeLien;
        vue.labTitreFormulaire.setText("Nouveau(elle) " + typeLien + " :");
        if (typeLien.equals("conjoint")) 
            {
            String sexeOppose = arbre.getSexeOppose(vue.personneCourante);
            vue.afficherFormulaireConjointNouveau(sexeOppose);
            } 
            else { vue.afficherFormulairePersonne(sexeAuto); }
            return;
        }
        String[] options = {"Personne existante", "Nouvelle personne"};
        int choix = JOptionPane.showOptionDialog(vue,"Cette personne existe-t-elle deja ?", "Ajouter " + typeLien,JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null, options, options[0]);

        if (choix == 0) 
        {String[] noms = new String[arbre.listMembres.size()];
        for (int i = 0; i < arbre.listMembres.size(); i++) 
        { noms[i] = arbre.listMembres.get(i).prenom + " " + arbre.listMembres.get(i).nom; }
        String nom = (String) JOptionPane.showInputDialog(vue, "Choisir :", "Choisir",JOptionPane.QUESTION_MESSAGE, null, noms, noms[0]);
        if (nom == null) 
            {return;}
        Personne p = null;
            for (int i = 0; i < arbre.listMembres.size(); i++) 
            { if ((arbre.listMembres.get(i).prenom + " " + arbre.listMembres.get(i).nom).equals(nom)) 
                { p = arbre.listMembres.get(i); } }
            if (p == null) 
                { return;}
            if (typeLien.equals("conjoint")) 
            {personneEnAttente = p;
            vue.modeFormulaire = "conjoint_existant";
            vue.labTitreFormulaire.setText("Union avec " + p.prenom + " " + p.nom + " :");
            vue.afficherFormulaireConjointExistant();
            } 
            else {appliquerLien(typeLien, p);}
        } 
        else if (choix == 1) 
        {vue.modeFormulaire = typeLien;
        vue.labTitreFormulaire.setText("Nouveau(elle) " + typeLien + " :");
        if (typeLien.equals("conjoint")) 
            {String sexeOppose = arbre.getSexeOppose(vue.personneCourante);
            vue.afficherFormulaireConjointNouveau(sexeOppose);
            } 
            else { vue.afficherFormulairePersonne(sexeAuto); }
        }
    }
    public void valider() 
    {if (vue.modeFormulaire.equals("conjoint_existant")) 
        {
        if (personneEnAttente == null)
        { vue.labErreur.setText("Erreur interne !"); 
        return; 
        }
        LocalDate dateMariage = null;
        if (!vue.sansMarriage.isSelected()) 
        {dateMariage = arbre.convertirDate(vue.champJourU.getText().trim(),vue.champMoisU.getText().trim(),vue.champAnneeU.getText().trim());
        if (dateMariage == null) 
        { vue.labErreur.setText("Date de mariage invalide !");
        return; 
        }
            }
            String err = arbre.verifierLienConjoint(vue.personneCourante, personneEnAttente);
            if (err != null) 
            { vue.labErreur.setText(err); 
            return; 
            }
            int result = arbre.ajouterConjoint(vue.personneCourante, personneEnAttente, dateMariage);
            if (result == 1) 
            {vue.labErreur.setText("Union deja existante !"); 
            return; 
            }
            if (result == 2)
             { vue.labErreur.setText("Impossible : meme sexe !");
             return; 
            }
            finaliserApresLien();
            return;
        }

        if (vue.modeFormulaire.equals("conjoint")) 
        {
        String prenom = vue.champPrenom.getText().trim();
        String nom    = vue.champNom.getText().trim();
        String sexe   = vue.champSexe.getText().trim();

        String erreur = arbre.verifierPersonne(prenom, nom, sexe);
        boolean existeDeja = erreur != null && erreur.equals(prenom + " " + nom + " existe deja !");
        if (erreur != null && !existeDeja) 
        {vue.labErreur.setText(erreur); 
        return; }

        LocalDate dn = arbre.convertirDate(
        vue.champJourN.getText().trim(),
        vue.champMoisN.getText().trim(),
        vue.champAnneeN.getText().trim()
        );

        if (dn == null && !existeDeja) 
        {vue.labErreur.setText("Date de naissance invalide !");
         return; 
        }

        LocalDate dm = null;
        String jm = vue.champJourM.getText().trim();
        String mm = vue.champMoisM.getText().trim();
        String am = vue.champAnneeM.getText().trim();
        if (!jm.isEmpty() || !mm.isEmpty() || !am.isEmpty()) 
            {dm = arbre.convertirDate(jm, mm, am);
        if (dm == null) 
            {vue.labErreur.setText("Date de décès invalide !"); 
        return; }
        if (dn != null && !dm.isAfter(dn)) 
        { vue.labErreur.setText("Date décès doit etre apres naissance !"); 
        return; }
        }

        LocalDate dateMariage = null;
        if (!vue.sansMarriage.isSelected()) 
        {dateMariage = arbre.convertirDate(vue.champJourU.getText().trim(),vue.champMoisU.getText().trim(),vue.champAnneeU.getText().trim());
            if (dateMariage == null) 
            {vue.labErreur.setText("Date de mariage invalide !"); 
            return; 
            }
        }

        Personne p;
        if (existeDeja) 
        {p = arbre.trouver(prenom, nom); }
        else 
        {if (sexe.equalsIgnoreCase("H")) 
            { p = new Homme(nom, prenom, "H", dn, dm, null, null, arbre); }
        else { p = new Femme(nom, prenom, "F", dn, dm, null, null, arbre); }
        arbre.ajouter(p);
        vue.rafraichirListe();
        }

        String err = arbre.verifierLienConjoint(vue.personneCourante, p);
        if (err != null) 
        {vue.labErreur.setText(err); 
        return; 
        }
            
        int result = arbre.ajouterConjoint(vue.personneCourante, p, dateMariage);
        if (result == 1) 
        {vue.labErreur.setText("Union deja existante !"); 
        return; 
        }
        if (result == 2) 
        {vue.labErreur.setText("Impossible : meme sexe !"); 
        return; }
        finaliserApresLien();
        return;
        }

        String prenom = vue.champPrenom.getText().trim();
        String nom    = vue.champNom.getText().trim();
        String sexe   = vue.champSexe.getText().trim();

        String erreur = arbre.verifierPersonne(prenom, nom, sexe);
        boolean existeDeja = erreur != null && erreur.equals(prenom + " " + nom + " existe deja !");
        if (erreur != null && !existeDeja) 
        {vue.labErreur.setText(erreur); 
        return; 
        }

        LocalDate dn = arbre.convertirDate( vue.champJourN.getText().trim(),vue.champMoisN.getText().trim(),vue.champAnneeN.getText().trim());
        if (dn == null && !existeDeja) 
        {vue.labErreur.setText("Date de naissance invalide !"); 
        return; 
        }

        LocalDate dm = null;
        String jm = vue.champJourM.getText().trim();
        String mm = vue.champMoisM.getText().trim();
        String am = vue.champAnneeM.getText().trim();
        if (!jm.isEmpty() || !mm.isEmpty() || !am.isEmpty()) 
        {dm = arbre.convertirDate(jm, mm, am);
        if (dm == null) 
        {vue.labErreur.setText("Date de décès invalide !"); 
        return; 
        }
        if (dn != null && !dm.isAfter(dn)) 
            { vue.labErreur.setText("Date décès doit etre apres naissance !"); 
        return; 
        }
        }

        if (!vue.modeFormulaire.equals("personne") && !existeDeja && vue.personneCourante != null) 
        {String errLien = arbre.verifierLienAvantCreation(vue.modeFormulaire, vue.personneCourante, sexe, dn);
        if (errLien != null) 
        {vue.labErreur.setText(errLien); 
        return;}
        }

        Personne p;
        if (existeDeja) 
        {p = arbre.trouver(prenom, nom); 
        }
        else 
        {if (sexe.equalsIgnoreCase("H")) 
        {p = new Homme(nom, prenom, "H", dn, dm, null, null, arbre); 
        }
        else { 
        p = new Femme(nom, prenom, "F", dn, dm, null, null, arbre); 
        }
        arbre.ajouter(p);
        vue.rafraichirListe();
        }

        appliquerLien(vue.modeFormulaire, p);
    }

    public void appliquerLien(String typeLien, Personne p) 
    {
        Personne courant = vue.personneCourante;

        if (typeLien.equals("personne")) 
        {finaliserApresLien(); 
        return; }

        if (typeLien.equals("père")) 
        {String err = arbre.verifierLienParent(courant, p, "père");
        if (err != null) 
        {vue.labErreur.setText(err); 
        return; 
        }
        courant.ajouterPere((Homme) p);
        }

        if (typeLien.equals("mère")) 
        {String err = arbre.verifierLienParent(courant, p, "mère");
        if (err != null) 
        { vue.labErreur.setText(err); 
        return; 
        }
        courant.ajouterMere((Femme) p);
        }

        if (typeLien.equals("enfant")) 
        {String err = arbre.verifierLienEnfant(courant, p);
        if (err != null) { vue.labErreur.setText(err); 
        return; }
        Vector<String> conjoints = arbre.getNomsConjoints(courant);
        int indexMariage = 0;
        if (conjoints.size() > 1) 
        {String[] tab = conjoints.toArray(new String[0]);
        String choix = (String) JOptionPane.showInputDialog(vue,"Avec quel(le) conjoint(e) ?", "Choisir",JOptionPane.QUESTION_MESSAGE, null, tab, tab[0]);
            if (choix == null) 
            {return;}
            for (int i = 0; i < tab.length; i++) 
                {if (tab[i].equals(choix)) 
                {indexMariage = i; } 
            }
            }
            arbre.ajouterEnfantAvecChoix(courant, p, indexMariage);
        }

        finaliserApresLien();
    }

    public void finaliserApresLien() 
    {personneEnAttente = null;
     vue.afficherLiens();
    vue.labErreur.setText(" ");
    vue.modeFormulaire = "personne";
    vue.labTitreFormulaire.setText("Nouvelle personne :");        
    vue.afficherFormulairePersonne("");
    }
}