package tp2;
import java.util.Scanner;
public class Exercice6 {

	
		    // Algo pour trouver la somme maximale
		    public static int sommaxstab(int[] tab) {
		        int maxCrnt = tab[0];
		        int maxGlbl = tab[0];

		        for (int i = 1; i < tab.length; i++) {
		        	maxCrnt = Math.max(tab[i], maxCrnt + tab[i]);
		        	maxGlbl = Math.max(maxGlbl, maxCrnt);
		        }

		        return maxGlbl;
		    }

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Entrez la taille du tableau : ");
		        int n = sc.nextInt();
		        int[] tab = new int[n];

		        System.out.println("Entrez les éléments du tableau :");
		        for (int i = 0; i < n; i++) tab[i] = sc.nextInt();

		        // Affichage du tableau
		        System.out.print("Le tableau saisi est : [ ");
		        for (int i = 0; i < n; i++) System.out.print(tab[i] + " ");
		        System.out.println("]");

		        int sommax = sommaxstab(tab);
		        System.out.println(" La somme maximale d'une sous-suite contigue = " + sommax);

		        sc.close();
		   
	}

}
