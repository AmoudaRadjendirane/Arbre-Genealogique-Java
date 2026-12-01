

import javax.swing.*;
import java.awt.event.*;


public class ControleurPrincipal implements ActionListener 
{
    ArbreGenealogique arbre;
    JButton saisie;
    JButton consultation;
    VuePrincipale vuePrincipale;

    public ControleurPrincipal(ArbreGenealogique a, JButton s, JButton c, VuePrincipale vp) 
    {arbre = a; 
    saisie = s;
    consultation = c; 
    vuePrincipale = vp; 
    }

    public void actionPerformed(ActionEvent e) 
    {
        if (e.getSource() == saisie) 
        {vuePrincipale.setVisible(false);
         VueSaisie vs = new VueSaisie(arbre, vuePrincipale);
        vs.pack();
        vs.show();
        }
        if (e.getSource() == consultation) 
        {if (arbre.listMembres.size() == 0) 
           { JOptionPane.showMessageDialog(null, "Aucune personne saisie !"); return; }
            vuePrincipale.setVisible(false);
            VueConsult vc = new VueConsult(arbre, vuePrincipale);
            vc.pack();
            vc.show();
        }
    }
}