
import javax.swing.*;
import java.awt.*;



public class VuePrincipale extends JFrame 
{ArbreGenealogique arbre;
JButton saisie = new JButton("Saisie");    
JButton consultation = new JButton("Consultation");
    public VuePrincipale(ArbreGenealogique a) 
    {arbre = a;
    this.setTitle("Arbre Genealogique");
    this.setPreferredSize(new Dimension(300, 120));
    JPanel panel = new JPanel(new FlowLayout());
    panel.add(saisie);
    panel.add(consultation);
    this.getContentPane().setLayout(new BorderLayout());
    this.getContentPane().add(panel, BorderLayout.CENTER);
    ControleurPrincipal cp = new ControleurPrincipal(arbre, saisie, consultation, this);
    saisie.addActionListener(cp);
    consultation.addActionListener(cp);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
