package tp2;
import java.util.Scanner;
public class Exercice1 {
	
	    // pour calculer la longueur de la plus longue sous-suite croissante
	    public static int lngss(int[] tableau) {
	        int taille = tableau.length;
	        if (taille == 0) return 0;

	        int[] lngs = new int[taille]; 
	        for (int i = 0; i < taille; i++) {
	            lngs[i] = 1; 
	        }

	        int maxLng = 1;
	        for (int i = 1; i < taille; i++) {
	            for (int j = 0; j < i; j++) {
	                if (tableau[j] < tableau[i]) {
	                    lngs[i] = Math.max(lngs[i], lngs[j] + 1);
	                }
	            }
	            maxLng = Math.max(maxLng, lngs[i]);
	        }

	        return maxLng;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez la taille du tableau : ");
	        int n = sc.nextInt();
	        int[] t = new int[n];

	        for (int i = 0; i < n; i++) {
	            System.out.print("tEntrez l'élément " + i + " = ");
	            t[i] = sc.nextInt();
	        }

	        int rslt = lngss(t);
	        System.out.println("^^la longueur de la sous-suite croissante maximale est " + rslt);

	        sc.close();
	    }
	}

