
import javax.swing.*;
import java.awt.event.*;

public class ControleurConsultation implements ActionListener 
{
    ArbreGenealogique arbre;
    VueConsult vue;
    VuePrincipale vuePrincipale;

    public ControleurConsultation(ArbreGenealogique a, VueConsult v, VuePrincipale vp) 
    { arbre = a;
     vue = v; 
    vuePrincipale = vp; 
    }

    public void actionPerformed(ActionEvent e) 
    {if (e.getSource() == vue.btnQuitter) 
        { vue.setVisible(false); 
        vuePrincipale.setVisible(true); 
        }

        if (e.getSource() == vue.btnArbre) 
        {vue.panelSelectionUne.setVisible(false);
        vue.panelLien.setVisible(false);
        VueAfficherArbre vaa = new VueAfficherArbre(arbre);
        vaa.pack();
        vaa.show();
        }

        if (e.getSource() == vue.btnAncetres) 
        {vue.modeCourant = "ancetres";
        vue.labTitreUne.setText("Personne : ");
        vue.panelSelectionUne.setVisible(true);
        vue.panelLien.setVisible(false);
         vue.zoneResultat.setText("Choisissez une personne.");
        }

        if (e.getSource() == vue.btnFreres) 
        {vue.modeCourant = "freres";
        vue.labTitreUne.setText("Personne : ");
        vue.panelSelectionUne.setVisible(true);
        vue.panelLien.setVisible(false);
        vue.zoneResultat.setText("Choisissez une personne.");
        }

        if (e.getSource() == vue.btnCousins) 
        {vue.modeCourant = "cousins";
        vue.labTitreUne.setText("Personne : ");
        vue.panelSelectionUne.setVisible(true);           
         vue.panelLien.setVisible(false);
        vue.zoneResultat.setText("Choisissez une personne.");
        }

        if (e.getSource() == vue.btnLien) 
        {vue.modeCourant = "lien";
        vue.panelSelectionUne.setVisible(false);
        vue.panelLien.setVisible(true);
        vue.zoneResultat.setText("Choisissez deux personnes.");
        }

        if (e.getSource() == vue.btnChercherUne) 
        {int index = vue.listeUne.getSelectedIndex();
            if (index < 0) 
            { return; 
            }
            Personne p = arbre.listMembres.get(index);
            if (vue.modeCourant.equals("ancetres"))
             { vue.zoneResultat.setText(p.getAncetres()); 
             }
            if (vue.modeCourant.equals("freres")) 
            { vue.zoneResultat.setText(p.getFreresSoeurs()); 
           }
            if (vue.modeCourant.equals("cousins")) 
            { vue.zoneResultat.setText(p.getCousins()); }
        }

        if (e.getSource() == vue.btnChercherLien) 
        {int i1 = vue.liste1.getSelectedIndex();
        int i2 = vue.liste2.getSelectedIndex();
        if (i1 < 0 || i2 < 0) 
        { return; 
        }            
        Personne p1 = arbre.listMembres.get(i1);
        Personne p2 = arbre.listMembres.get(i2);
        vue.zoneResultat.setText(arbre.getLienParente(p1, p2));
        }
    }
}