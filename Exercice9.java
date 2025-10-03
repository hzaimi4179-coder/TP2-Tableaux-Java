package tp2;
import java.util.Scanner;

public class Exercice9 {

    // La fonc pour calculer la différence absolue des sommes diagonales
    public static void difdiago(int[][] mat) {
        int n = mat.length;
        int somprincip = 0;
        int somsecond = 0;

        for (int i = 0; i < n; i++) {
        	somprincip += mat[i][i];           // diagonale principale
        	somsecond += mat[i][n - 1 - i];  // diagonale secondaire
        }

        int diffabs = Math.abs(somprincip - somsecond);

        System.out.println("^^la somme diagonale principale^^ : " + somprincip);
        System.out.println("^^ La somme diagonale secondaire^^ : " + somsecond);
        System.out.println("^^ La différence absolue^^ : " + diffabs);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille de la matrice carrée : ");
        int n = sc.nextInt();
        int[][] mat = new int[n][n];

        System.out.println("Entrez les éléments de la matrice :");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                mat[i][j] = sc.nextInt();

        // L'a3ffichage de la matrice
        System.out.println("\n *La matrice saisie :");
        for (int i = 0; i < n; i++) {
            System.out.print("| ");
            for (int j = 0; j < n; j++)
                System.out.print(mat[i][j] + " ");
            System.out.println("|");
        }

        // Calcul et affichage de la différence diagonale
        difdiago(mat);

        sc.close();
    }
}
