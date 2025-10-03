package tp2;
import java.util.Scanner;

public class Exercice10 {

    // La fonc qui vérifie si une matrice 3x3 est magique
    public static boolean estmagi(int[][] mat) {
        int som = 0;

        // La somme du 1st ligne comme reference
        for (int j = 0; j < 3; j++)
            som += mat[0][j];

        // Verification des lignes
        for (int i = 1; i < 3; i++) {
            int s = 0;
            for (int j = 0; j < 3; j++)
                s += mat[i][j];
            if (s != som) return false;
        }

        // Verification des colonnes
        for (int j = 0; j < 3; j++) {
            int s = 0;
            for (int i = 0; i < 3; i++)
                s += mat[i][j];
            if (s != som) return false;
        }

        // verif diagonale principale
        int diag1 = mat[0][0] + mat[1][1] + mat[2][2];
        if (diag1 != som) return false;

        // Verif diagonale secondaire
        int diag2 = mat[0][2] + mat[1][1] + mat[2][0];
        if (diag2 != som) return false;

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] mat = new int[3][3];

        System.out.println("Entrez les 9 éléments de la matrice 3x3 :");
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                mat[i][j] = sc.nextInt();

        // Affichage clair de la matrice
        System.out.println("\n * La matrice saisie :");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++)
                System.out.print(mat[i][j] + " ");
            System.out.println("|");
        }

        // Vérification
        if (estmagi(mat)) {
            System.out.println("\n ^^La matrice est magique ^^");
        } else {
            System.out.println("\n^^La matrice n'est pas magique^^ ");
        }

        sc.close();
    }
}
