package test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Tableau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> noms  = new ArrayList<>();
        ArrayList<Double> notes = new ArrayList<>();

        String saisie = "";
        while (true) {
            System.out.print("Nom étudiant (ou 'fin' pour arrêter) : ");
            saisie = sc.nextLine();
            if (saisie.equals("fin")) break;

            System.out.print("Note de " + saisie + " : ");
            double note = sc.nextDouble();
            sc.nextLine();

            noms.add(saisie);
            notes.add(note);
        }

        if (notes.isEmpty()) {
            System.out.println("Aucun étudiant saisi.");
            return;
        }

        // Calculs
        double somme = 0;
        for (double n : notes) somme += n;

        System.out.println("\n--- Résultats ---");
        for (int i = 0; i < noms.size(); i++) {
            System.out.println(noms.get(i) + " : " + notes.get(i));
        }
        System.out.println("Moyenne : " + somme / notes.size());
        System.out.println("Note min : " + Collections.min(notes));
        System.out.println("Note max : " + Collections.max(notes));
    }
}