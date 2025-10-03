package tp2;
import java.util.Scanner;
public class Exercice3 {

	public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Entrez la taille n de la matrice : ");
		        int n = sc.nextInt();

		        int[][] mat = new int[n][n];

		        int val = 1;
		        int lineb = 0, linee = n - 1;
		        int colb = 0, cole = n - 1;

		        // Le remplissage en spirale
		        while (lineb <= linee && colb <= cole) {

		            for (int j = colb; j <= cole; j++) mat[lineb][j] = val++;
		            lineb++;

		            for (int i = lineb; i <= linee; i++) mat[i][cole] = val++;
		            cole--;

		            if (lineb <= linee) {
		                for (int j = cole; j >= colb; j--) mat[linee][j] = val++;
		                linee--;
		            }

		            if (colb <= cole) {
		                for (int i = linee; i >= lineb; i--) mat[i][colb] = val++;
		                colb++;
		            }
		        }

		        // pour avoir un affichage clair avec bordures
		        System.out.println("\n ^^la matrice spirale^^ ");
		        for (int i = 0; i < n; i++) {
		            System.out.print("| ");
		            for (int j = 0; j < n; j++) {
		                System.out.printf("%3d ", mat[i][j]);
		            }
		            System.out.println("|");
		        }

		        sc.close();
		    }

	}

