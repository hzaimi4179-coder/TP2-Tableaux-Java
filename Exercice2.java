package tp2;
import java.util.Scanner;

public class Exercice2 {

    // pour afficher les pivots
    public static void affpivot(int[] t) {
        int n = t.length;

        // pour afficher le tableau complet
        System.out.print("Tableau : [");
        for (int i = 0; i < n; i++) {
            System.out.print(t[i]);
            if (i < n - 1) System.out.print(", ");
        }
        System.out.println("]");

        // pour trouver et afficher les pivots
        System.out.print("Pivots trouvés : ");
        boolean trouve = false;
        for (int i = 0; i < n; i++) {
            boolean estPivot = true;

            // pour verifier tous les elements à gauche
            for (int j = 0; j < i; j++) {
                if (t[j] > t[i]) {
                    estPivot = false;
                    break;
                }
            }

            // pour verifier tous les elements à droite
            if (estPivot) {
                for (int j = i + 1; j < n; j++) {
                    if (t[j] < t[i]) {
                        estPivot = false;
                        break;
                    }
                }
            }

            if (estPivot) {
                System.out.print(t[i] + " ");
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.print("Aucun pivot trouvé");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille de votre tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Entrez l'élément " + (i + 1) + " : ");
            t[i] = sc.nextInt();
        }

        affpivot(t);

        sc.close();
    }
}
