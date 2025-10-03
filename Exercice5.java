package tp2;
import java.util.Scanner;

public class Exercice5 {
	
    public static boolean permutc(int[] tab) {
        int n = tab.length;
        boolean[] present = new boolean[n];

        // Verification 
        for (int i = 0; i < n; i++) {
            if (tab[i] < 1 || tab[i] > n) return false;
            present[tab[i] - 1] = true;
        }
        for (boolean b : present) if (!b) return false;

        // Trouver la position du 1
        int start = 0;
        for (int i = 0; i < n; i++) {
            if (tab[i] == 1) {
                start = i;
                break;
            }
        }

        for (int i = 0; i < n; i++) {
            if (tab[(start + i) % n] != i + 1) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] tab = new int[n];

        System.out.println("Entrez les éléments du tableau :");
        for (int i = 0; i < n; i++) tab[i] = sc.nextInt();

        // L'affichage du tab
        System.out.print("Tableau saisi : [ ");
        for (int i = 0; i < n; i++) System.out.print(tab[i] + " ");
        System.out.println("]");

        if (permutc(tab)) {
            System.out.println("^^Le tableau est une permutation circulaire valide^^");
        } else {
            System.out.println("^^Le tableau n'est pas une permutation circulaire^^");
        }

        sc.close();
    }
}
