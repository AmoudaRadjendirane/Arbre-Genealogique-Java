import javax.swing.*;
import java.awt.*;
import java.util.*;

public class VueAfficherArbre extends JFrame 
{
    ArbreGenealogique arbre;

    public VueAfficherArbre(ArbreGenealogique a) 
    {
        arbre = a;
        this.setTitle("Arbre Genealogique");
        this.setPreferredSize(new Dimension(700, 600));
        JTextArea texte = new JTextArea();
        texte.setEditable(false);
        texte.setText(dessinerArbre());
        JScrollPane scroll = new JScrollPane(texte);
        this.getContentPane().setLayout(new BorderLayout());
        this.getContentPane().add(scroll, BorderLayout.CENTER);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

public String dessinerArbre() 
{String res = "";
    for (int i = 0; i < arbre.listMembres.size(); i++) 
    {Personne p = arbre.listMembres.get(i);
        if (p.pere == null && p.mere == null) 
        {res = res + arbre.getSousArbre(p, 0) + "\n";
        }
    }
    return res;
}
   
}