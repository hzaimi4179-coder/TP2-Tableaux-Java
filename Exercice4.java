package tp2;
import java.util.Scanner;
public class Exercice4 {

	public static void main(String[] args) {
	
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Entrez le nombre de lignes : ");
		        int lines = sc.nextInt();
		        System.out.print("Entrez le nombre de colonnes : ");
		        int cols = sc.nextInt();

		        int[][] mat = new int[lines][cols];
		        System.out.println("Entrez les éléments soit 0 ou bien 1 :");
		        for (int i = 0; i < lines; i++)
		            for (int j = 0; j < cols; j++)
		                mat[i][j] = sc.nextInt();

		        int maxSrfce = 0;
		        int startL = 0, startC = 0, endL = 0, endC = 0;

		        for (int i1 = 0; i1 < lines; i1++) {
		            for (int j1 = 0; j1 < cols; j1++) {
		                if (mat[i1][j1] == 1) {
		                    int largeur = cols;
		                    for (int i2 = i1; i2 < lines && mat[i2][j1] == 1; i2++) {
		                        int curntLarg = 0;
		                        while (curntLarg + j1 < cols && mat[i2][j1 + curntLarg] == 1)
		                            curntLarg++;
		                        largeur = Math.min(largeur, curntLarg);
		                        int srfce = largeur * (i2 - i1 + 1);
		                        if (srfce > maxSrfce) {
		                            maxSrfce = srfce;
		                            startL = i1; endL = i2;
		                            startC = j1; endC = j1 + largeur - 1;
		                        }
		                    }
		                }
		            }
		        }

		        // Affichage clair
		        System.out.println("\nMatrice binaire :");
		        for (int i = 0; i < lines; i++) {
		            System.out.print("| ");
		            for (int j = 0; j < cols; j++)
		                System.out.print(mat[i][j] + " ");
		            System.out.println("|");
		        }

		        if (maxSrfce > 0) {
		            System.out.println("\nPlus grand rectangle de 1 trouvé :");
		            System.out.println("Surface = " + maxSrfce);
		            System.out.println("Coordonnées : ligne " + startL + " à " + endL +
		                               ", colonne " + startC + " à " + endC);
		        } else {
		            System.out.println("\nAucun rectangle de 1 trouvé.");
		        }

		        sc.close();
		    }

	}

