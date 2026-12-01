
import javax.swing.*;

import java.awt.*;

public class VueConsult extends JFrame 
{ArbreGenealogique arbre;
VuePrincipale vuePrincipale;
JButton btnArbre = new JButton("Afficher l'arbre");
JButton btnAncetres = new JButton("Ancetres");
JButton btnFreres = new JButton("Freres/soeurs");
JButton btnCousins = new JButton("Cousins");
JButton btnLien = new JButton("Lien de parente");
JButton btnQuitter = new JButton("Quitter");
JTextArea zoneResultat = new JTextArea();
String modeCourant = "";

JPanel panelSelectionUne = new JPanel(new FlowLayout(FlowLayout.LEFT));
JComboBox<String> listeUne = new JComboBox<String>();
JButton btnChercherUne = new JButton("Chercher");
JLabel labTitreUne = new JLabel("Personne : ");
JPanel panelLien = new JPanel(new FlowLayout(FlowLayout.LEFT));
JComboBox<String> liste1 = new JComboBox<String>();
JComboBox<String> liste2 = new JComboBox<String>();
JButton btnChercherLien = new JButton("Chercher");

public VueConsult(ArbreGenealogique a, VuePrincipale vp) 
{arbre = a;
 vuePrincipale = vp;
 this.setTitle("Consultation");
 this.setPreferredSize(new Dimension(650, 480));
 zoneResultat.setEditable(false);
 zoneResultat.setFont(new Font("Monospaced", Font.PLAIN, 13));
    for (int i = 0; i < arbre.listMembres.size(); i++) 
    {String n = arbre.listMembres.get(i).prenom + " " + arbre.listMembres.get(i).nom;
    listeUne.addItem(n);
    liste1.addItem(n);
    liste2.addItem(n);
    }
    panelSelectionUne.add(labTitreUne);
    panelSelectionUne.add(listeUne);
    panelSelectionUne.add(btnChercherUne);
    panelSelectionUne.setVisible(false);
    panelLien.add(new JLabel("P1 : "));
    panelLien.add(liste1);
    panelLien.add(new JLabel("P2 : "));
    panelLien.add(liste2);
    panelLien.add(btnChercherLien);
    panelLien.setVisible(false);

    JPanel panelNord = new JPanel(new BorderLayout());
    panelNord.add(panelSelectionUne, BorderLayout.NORTH);
    panelNord.add(panelLien, BorderLayout.SOUTH);

    JPanel panelBoutons = new JPanel(new GridLayout(7, 1, 3, 10));
    panelBoutons.add(btnArbre);
    panelBoutons.add(btnAncetres);
    panelBoutons.add(btnFreres);
    panelBoutons.add(btnCousins);
    panelBoutons.add(btnLien);
    panelBoutons.add(btnQuitter);

    JPanel panelCentre = new JPanel(new BorderLayout());
    panelCentre.add(panelNord, BorderLayout.NORTH);
    panelCentre.add(new JScrollPane(zoneResultat), BorderLayout.CENTER);

    this.getContentPane().setLayout(new BorderLayout());
    this.getContentPane().add(panelBoutons, BorderLayout.WEST);
    this.getContentPane().add(panelCentre, BorderLayout.CENTER);

    ControleurConsultation cc = new ControleurConsultation(arbre, this, vuePrincipale);
    btnArbre.addActionListener(cc);
    btnAncetres.addActionListener(cc);
    btnFreres.addActionListener(cc);
    btnCousins.addActionListener(cc);
    btnLien.addActionListener(cc);
    btnQuitter.addActionListener(cc);
    btnChercherUne.addActionListener(cc);
    btnChercherLien.addActionListener(cc);

    this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
}
}