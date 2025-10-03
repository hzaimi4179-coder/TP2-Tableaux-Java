package tp2;
import java.util.Scanner;
public class Exercice8 {

		    // fonc pour afficher les nombres manquants
		    public static void affnmbrmanqnts(int[] tab) {
		        int n = tab.length;

		        System.out.print("Les nombres manquants : ");
		        boolean nomanqnt = true;

		        for (int i = 1; i <= n; i++) {
		            boolean trouve = false;
		            for (int j = 0; j < n; j++) {
		                if (tab[j] == i) {
		                    trouve = true;
		                    break;
		                }
		            }
		            if (!trouve) {
		                System.out.print(i + " ");
		                nomanqnt = false;
		            }
		        }

		        if (nomanqnt) {
		            System.out.print("Aucun");
		        }
		        System.out.println();
		    }

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Entrez la taille de votre tab : ");
		        int n = sc.nextInt();
		        int[] tab = new int[n];

		        System.out.println("Entrez les éléments du tab :");
		        for (int i = 0; i < n; i++) tab[i] = sc.nextInt();

		        System.out.print("Le tableau saisi : [ ");
		        for (int i = 0; i < n; i++) System.out.print(tab[i] + " ");
		        System.out.println("]");

		        // L'affichage des nombres manquants
		        affnmbrmanqnts(tab);

		        sc.close();

	}

}
