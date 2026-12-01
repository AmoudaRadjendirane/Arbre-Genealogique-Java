import java.util.*;
import java.time.LocalDate;

public class Main
{public static void main(String[] args)
{ArbreGenealogique arbre = new ArbreGenealogique(LocalDate.now());
VuePrincipale vp = new VuePrincipale(arbre);
vp.pack();
vp.show();
}}