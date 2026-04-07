package test;

import java.util.Scanner;

public class Tableau {


	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Combien d'étudiants ? ");
	        int n = sc.nextInt();
	        sc.nextLine();

	        String[] noms  = new String[n];
	        double[] notes = new double[n];

	        for (int i = 0; i < n; i++) {
	            System.out.print("Nom étudiant " + (i + 1) + " : ");
	            noms[i] = sc.nextLine();

	            System.out.print("Note de " + noms[i] + " : ");
	            notes[i] = sc.nextDouble();
	            sc.nextLine();
	        }

	        // Calculs
	        double somme = 0, min = notes[0], max = notes[0];
	        for (int i = 0; i < n; i++) {
	            somme += notes[i];
	            if (notes[i] < min) min = notes[i];
	            if (notes[i] > max) max = notes[i];
	        }

	        System.out.println("\n--- Résultats ---");
	        for (int i = 0; i < n; i++) {
	            System.out.println(noms[i] + " : " + notes[i]);
	        }
	        System.out.println("Moyenne : " + somme / n);
	        System.out.println("Note min : " + min);
	        System.out.println("Note max : " + max);
	}
	
}
