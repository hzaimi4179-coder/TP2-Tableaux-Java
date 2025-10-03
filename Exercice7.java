package tp2;
import java.util.Scanner;

public class Exercice7 {

	//Si le tableau contient n éléments, un entier x est majoritaire si il apparaît strictement plus de n/2 fois

    // La fonc pour trouver l'élément majoritaire
    public static int elmnttmaj(int[] tab) {
        int n = tab.length;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (tab[j] == tab[i]) {
                    count++;
                }
            }
            if (count > n / 2) {
                return tab[i];
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille de votre tab : ");
        int n = sc.nextInt();
        int[] tab = new int[n];

        System.out.println("Entrez les éléments du tab :");
        for (int i = 0; i < n; i++) tab[i] = sc.nextInt();

        // L'affichage du tab
        System.out.print("Le tableau saisi : [ ");
        for (int i = 0; i < n; i++) System.out.print(tab[i] + " ");
        System.out.println("]");

        int majo = elmnttmaj(tab);
        if (majo != -1) {
            System.out.println("L'élément majoritaire est : " + majo);
        } else {
            System.out.println("^^Aucun élément n'est majoritaire^^");
        }

        sc.close();
    }
}
