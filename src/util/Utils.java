package util;

import java.util.Scanner;

public class Utils {

    // Pour lire un entier (choix de menu)
    public static int lireEntier(Scanner sc) {
        while (true) {
            try {
                
                String ligne = sc.nextLine().trim();
                return Integer.parseInt(ligne);
            } catch (NumberFormatException e) {
                System.out.print("Saisie invalide, veuillez entrez un nombre : ");
            }
        }
    }

    // Pour lire un montant (depot, retrait, transfert)
    public static double lireDouble(Scanner sc) {
        while (true) {
            try {
                double val = Double.parseDouble(sc.nextLine());
                return val;
            } catch (NumberFormatException e) {
                System.out.print("Saisie invalide, veuillez entrer entrez un montant : ");
            }
        }
    }
}