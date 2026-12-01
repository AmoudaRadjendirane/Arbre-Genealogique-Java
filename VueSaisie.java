
import javax.swing.*;

import java.awt.*;

public class VueSaisie extends JFrame 
{
    ArbreGenealogique arbre;
    VuePrincipale vuePrincipale;
    Personne personneCourante = null;
    String modeFormulaire = "personne";

    JComboBox<String> listePersonnes = new JComboBox<String>();
    JButton btnAjouterPersonne= new JButton("Ajouter personne");
    JButton btnAjouterPere= new JButton("Ajouter pere");
    JButton btnAjouterMere = new JButton("Ajouter mere");
    JButton btnAjouterConjoint = new JButton("Ajouter conjoint");
    JButton btnAjouterEnfant= new JButton("Ajouter enfant");
    JButton btnQuitter= new JButton("Quitter");

    JTextArea zoneLiens =new JTextArea(6, 20);

    JLabel  labTitreFormulaire = new JLabel("Nouvelle personne :");
    JTextField champPrenom= new JTextField(10);
    JTextField champNom= new JTextField(10);
    JLabel  labSexe= new JLabel("    Sexe (H/F) : ");
    JTextField champSexe= new JTextField(3);
    JTextField champJourN= new JTextField(2);
    JTextField champMoisN= new JTextField(2);
    JTextField champAnneeN= new JTextField(4);
    JTextField champJourM= new JTextField(2);
    JTextField champMoisM = new JTextField(2);
    JTextField champAnneeM= new JTextField(4);
    JTextField champJourU = new JTextField(2);
    JTextField champMoisU= new JTextField(2);
    JTextField champAnneeU= new JTextField(4);
    JCheckBox  sansMarriage = new JCheckBox(" Union libre ?");
    JButton btnValider= new JButton("Valider");
    JLabel labErreur = new JLabel(" ");

    JLabel labDateNaissance = new JLabel("    Date naissance : ");
    JLabel labDateDeces= new JLabel("    Date décès : ");
    JLabel labDateMariage= new JLabel("    Date mariage : ");

    JPanel panelFormulaire;
    JPanel pdN;
    JPanel pdM;
    JPanel pdU;

    public VueSaisie(ArbreGenealogique a, VuePrincipale vp) 
    {arbre = a;
    vuePrincipale = vp;
    this.setTitle("Saisie");
    this.setPreferredSize(new Dimension(750, 560));

    limiterSaisie(champJourN, 2); 
    limiterSaisie(champMoisN, 2); 
    limiterSaisie(champAnneeN, 4);
    limiterSaisie(champJourM, 2);
     limiterSaisie(champMoisM, 2); 
     limiterSaisie(champAnneeM, 4);
    limiterSaisie(champJourU, 2);
     limiterSaisie(champMoisU, 2);
     
     limiterSaisie(champAnneeU, 4);
    zoneLiens.setEditable(false);
    rafraichirListe();

    JPanel panelHaut = new JPanel(new FlowLayout(FlowLayout.LEFT));
    panelHaut.add(new JLabel("Personne courante : "));
    panelHaut.add(listePersonnes);
    JPanel panelBoutons = new JPanel(new GridLayout(7, 1, 3, 3));
    panelBoutons.add(btnAjouterPersonne);
    panelBoutons.add(btnAjouterPere);
    panelBoutons.add(btnAjouterMere);
    panelBoutons.add(btnAjouterConjoint);
    panelBoutons.add(btnAjouterEnfant);
    panelBoutons.add(btnQuitter);
    JPanel panelLiens = new JPanel(new BorderLayout());
    panelLiens.add(new JLabel("Liens :"), BorderLayout.NORTH);
    panelLiens.add(new JScrollPane(zoneLiens), BorderLayout.CENTER);

    panelFormulaire = new JPanel(new GridLayout(9, 2, 3, 3));
    panelFormulaire.add(labTitreFormulaire);
    panelFormulaire.add(new JLabel(""));
    panelFormulaire.add(new JLabel("    Prenom : "));
    panelFormulaire.add(champPrenom);
    panelFormulaire.add(new JLabel("    Nom : "));
    panelFormulaire.add(champNom);
    panelFormulaire.add(labSexe);
    panelFormulaire.add(champSexe);
    pdN = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
    pdN.add(champJourN); 
    pdN.add(new JLabel("/")); 
    pdN.add(champMoisN); 
    pdN.add(new JLabel("/"));
     pdN.add(champAnneeN);
    panelFormulaire.add(labDateNaissance);
    panelFormulaire.add(pdN);

    pdM = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
    pdM.add(champJourM); 
    pdM.add(new JLabel("/")); 
    pdM.add(champMoisM);
     pdM.add(new JLabel("/")); 
     pdM.add(champAnneeM);
    panelFormulaire.add(labDateDeces);
    panelFormulaire.add(pdM);

    pdU = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
    pdU.add(champJourU);
     pdU.add(new JLabel("/")); 
     pdU.add(champMoisU); 
     pdU.add(new JLabel("/")); 
    pdU.add(champAnneeU);
    panelFormulaire.add(labDateMariage);
    panelFormulaire.add(pdU);

    panelFormulaire.add(sansMarriage);
    panelFormulaire.add(new JLabel(""));
    panelFormulaire.add(labErreur);
    panelFormulaire.add(btnValider);
    afficherFormulairePersonne("");
    JPanel panelCentre = new JPanel(new BorderLayout());
    panelCentre.add(panelLiens, BorderLayout.CENTER);
    panelCentre.add(panelFormulaire, BorderLayout.SOUTH);

    this.getContentPane().setLayout(new BorderLayout());
    this.getContentPane().add(panelHaut, BorderLayout.NORTH);
    this.getContentPane().add(panelBoutons, BorderLayout.WEST);
    this.getContentPane().add(panelCentre, BorderLayout.CENTER);

    ControleurSaisie cs = new ControleurSaisie(arbre, this, vuePrincipale);
    listePersonnes.addActionListener(cs);
    btnAjouterPersonne.addActionListener(cs);
    btnAjouterPere.addActionListener(cs);
    btnAjouterMere.addActionListener(cs);
    btnAjouterConjoint.addActionListener(cs);
    btnAjouterEnfant.addActionListener(cs);
    btnValider.addActionListener(cs);
    btnQuitter.addActionListener(cs);

    this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }

    public void afficherLiens() 
    {zoneLiens.setText(arbre.getLiensPersonne(personneCourante)); }

    public void rafraichirListe() 
    {listePersonnes.removeAllItems();
        for (int i = 0; i < arbre.listMembres.size(); i++) 
        {Personne p = arbre.listMembres.get(i);
        listePersonnes.addItem(p.prenom + " " + p.nom);
        }
    }

    public void afficherFormulairePersonne(String sexeAuto) 
    {viderChamps();
    champSexe.setText(sexeAuto);
    champSexe.setEditable(sexeAuto.isEmpty());
    labSexe.setVisible(true);
    champSexe.setVisible(true);
    labDateNaissance.setVisible(true);
    pdN.setVisible(true);
    labDateDeces.setVisible(true);
    pdM.setVisible(true);
    labDateMariage.setVisible(false);
    pdU.setVisible(false);
    sansMarriage.setVisible(false);
    panelFormulaire.setVisible(true);
    labErreur.setText(" ");
    }

    public void afficherFormulaireConjointNouveau(String sexeOppose) 
    {viderChamps();
    champSexe.setText(sexeOppose);
    champSexe.setEditable(false);
    labSexe.setVisible(true);
    champSexe.setVisible(true);
    labDateNaissance.setVisible(true);
    pdN.setVisible(true);
    labDateDeces.setVisible(true);
    pdM.setVisible(true);
    labDateMariage.setVisible(true);
    pdU.setVisible(true);
    sansMarriage.setVisible(true);
    sansMarriage.setSelected(false);
    panelFormulaire.setVisible(true);
    labErreur.setText(" ");
    }

    public void afficherFormulaireConjointExistant() 
    {viderChamps();
    labSexe.setVisible(false);
    champSexe.setVisible(false);
    champPrenom.setVisible(false);
    champNom.setVisible(false);
    labDateNaissance.setVisible(false);
    pdN.setVisible(false);
    labDateDeces.setVisible(false);
    pdM.setVisible(false);
    labDateMariage.setVisible(true);
    pdU.setVisible(true);
    sansMarriage.setVisible(true);
    sansMarriage.setSelected(false);
    panelFormulaire.setVisible(true);
    labErreur.setText(" ");
    }

    public void viderChamps() 
    {champPrenom.setText(""); 
    champPrenom.setVisible(true); 
    champPrenom.setEditable(true);
    champNom.setText("");    
    champNom.setVisible(true);    
    champNom.setEditable(true);
    champSexe.setText("");
    champJourN.setText(""); 
    champMoisN.setText(""); 
    champAnneeN.setText("");
    champJourM.setText(""); 
    champMoisM.setText(""); 
    champAnneeM.setText("");
    champJourU.setText(""); 
    champMoisU.setText(""); 
    champAnneeU.setText("");
    sansMarriage.setSelected(false);
    }

    public void limiterSaisie(JTextField champ, int max) 
    {champ.addKeyListener(new java.awt.event.KeyAdapter() 
        {public void keyTyped(java.awt.event.KeyEvent e) 
            {if (e.getKeyChar() < '0' || e.getKeyChar() > '9') 
            { e.consume(); return;
             }
            if (champ.getText().length() >= max) 
            { e.consume(); 
            }
            }
        });
    }
}