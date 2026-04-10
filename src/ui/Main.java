package ui;

import dao.AdminDAO;
import model.Client;
import model.Marchand;
import service.ClientService;
import service.CompteService;
import service.MarchandService;
import java.util.Scanner;
import util.Utils;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClientService clientService = new ClientService();
        MarchandService marchandService = new MarchandService();
        AdminDAO adminDAO = new AdminDAO();

        int option = -1;
        while (option != 0) {
            System.out.println("|--------------------------------------------|");
            System.out.println("|         DALAL AK JAAM SI SENKALPE          |");
            System.out.println("|--------------------------------------------|");
            System.out.println("1 - Connexion Admin");
            System.out.println("2 - Connexion Client");
            System.out.println("3 - Connexion Marchand");
            System.out.println("4 - S'inscrire (Client)");
            System.out.println("5 - S'inscrire (Marchand)");
            System.out.println("0 - Quitter");
            System.out.print("\nVotre choix : ");
            option = Utils.lireEntier(sc);

            switch (option) {
                case 0:
                    System.out.println("DIEUREUDIEUF ! BA BENEN !");
                    break;
                case 1:
                    System.out.print("Login : ");        String login = sc.nextLine();
                    System.out.print("Mot de passe : "); String mdp   = sc.nextLine();
                    if (adminDAO.connecter(login, mdp)) {
                        System.out.println("\nConnexion admin réussie !");
                        new MenuAdmin().afficher();
                    } else {
                        System.out.println("Login ou mot de passe incorrect.");
                    }
                    break;
                case 2:
                    System.out.print("Téléphone : ");    String tel = sc.nextLine();
                    System.out.print("Mot de passe : "); String mdp2 = sc.nextLine();
                    Client client = clientService.connecter(tel, mdp2);
                    if (client != null) {
                        System.out.println("\n Bonjour " + client.getPrenom() + " !\n");
                        new MenuClient(client).afficher();
                    } else {
                        System.out.println("Téléphone ou mot de passe incorrect.");
                    }
                    break;
                case 3:
                    System.out.print("Nom du marchand : "); String nomM = sc.nextLine();
                    System.out.print("Mot de passe : ");    String mdpM = sc.nextLine();
                    Marchand marchand = marchandService.connecter(nomM, mdpM);
                    if (marchand != null) {
                        System.out.println("\n Bonjour " + marchand.getNom() + " !\n");
                        new MenuMarchand(marchand).afficher();
                    } else {
                        System.out.println("Nom ou mot de passe incorrect.");
                    }
                    break;
                case 4:
                    inscrireClient(sc, clientService);
                    break;
                case 5:
                    inscrireMarchand(sc, marchandService);
                    break;
                default:
                    System.out.println("Option invalide.");
            }
        }
    }

    private static void inscrireClient(Scanner sc, ClientService clientService) {
        System.out.println("\n--- Inscription Client ---");
        System.out.print("Nom : ");      String nom    = sc.nextLine();
        System.out.print("Prenom : ");   String prenom = sc.nextLine();

        String tel = "";
        while (true) {
            System.out.print("Téléphone (ex: 771234567) : ");
            tel = sc.nextLine().trim();
            if (clientService.estNumeroValide(tel)) break;
            System.out.println("Respectez le format : 7X XXX XX XX (70,75,76,77,78)");
        }

        System.out.print("Adresse : ");      String adresse = sc.nextLine();
        System.out.print("Mot de passe : "); String mdp     = sc.nextLine();

        if (clientService.ajouterClient(nom, prenom, tel, adresse, mdp)) {
            Client nouveau = clientService.rechercherClient(tel);
            if (nouveau != null) {
                CompteService compteService = new CompteService();
                boolean compteCree = compteService.creerCompte(nouveau.getId());
                if (compteCree)
                    System.out.println("\nInscription réussie ! Vous disposez maintenant d'un compte.");
                else
                    System.out.println("Inscription réussie mais il y a eu un problème lors de la création du compte.");
                new MenuClient(nouveau).afficher();
            }
        } else {
            System.out.println("\nUn compte avec ce numéro existe déjà.");
        }
    }

    private static void inscrireMarchand(Scanner sc, MarchandService marchandService) {
        System.out.println("\n--- Inscription Marchand ---");
        System.out.print("Nom du commerce : "); String nom = sc.nextLine();
        System.out.print("Téléphone : ");       String tel = sc.nextLine();
        System.out.print("Adresse : ");         String adr = sc.nextLine();
        System.out.print("Mot de passe : ");    String mdp = sc.nextLine();

        if (marchandService.inscrire(nom, tel, adr, mdp)) {
            Marchand m = marchandService.rechercherParNom(nom);
            if (m != null) {
                System.out.println("Votre compte marchand a été créé !");
                new MenuMarchand(m).afficher();
            }
        } else {
            System.out.println(" Ce nom de marchand est déjà utilisé.");
        }
    }
}
