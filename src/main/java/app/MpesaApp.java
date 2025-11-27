package app;

import models.*;
import services.OuvrierService;
import java.util.Scanner;
import java.util.UUID;

public class MpesaApp {
    private static final String CODE_USSD = "*1122#";
    private OuvrierService ouvrierService;
    private Scanner scanner;
    private Ouvrier compteActuel;

    public MpesaApp() {
        this.ouvrierService = new OuvrierService();
        this.scanner = new Scanner(System.in);
    }

    public void demarrer() {
        System.out.println("=== Bienvenue sur M-Pesa ===");
        System.out.print("Entrez le code USSD: ");
        String code = scanner.nextLine();

        if (!code.equals(CODE_USSD)) {
            System.out.println("Code USSD invalide !");
            return;
        }

        authentification();
        if (compteActuel != null) {
            afficherMenuPrincipal();
        }
    }

    private void authentification() {
        System.out.print("\nEntrez votre numéro de téléphone: ");
        String telephone = scanner.nextLine();

        compteActuel = ouvrierService.rechercherParTelephone(telephone);

        if (compteActuel == null) {
            System.out.println("Compte non trouvé. Création d'un nouveau compte...");
            creerNouveauCompte(telephone);
        } else {
            System.out.println("Bienvenue " + compteActuel.getNom() + " !");
        }
    }

    private void creerNouveauCompte(String telephone) {
        System.out.print("Entrez votre nom: ");
        String nom = scanner.nextLine();

        System.out.println("Choisissez la devise (1-CDF, 2-USD): ");
        int choixDevise = scanner.nextInt();
        scanner.nextLine();
        String devise = (choixDevise == 1) ? "CDF" : "USD";

        String id = UUID.randomUUID().toString().substring(0, 8);
        compteActuel = new Plombier(id, nom, telephone, 0.0, devise);
        ouvrierService.creerOuvrier(compteActuel);
    }

    private void afficherMenuPrincipal() {
        boolean continuer = true;
        while (continuer) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("Sélectionnez:");
            System.out.println("1. Compte mpesa CDF");
            System.out.println("2. Compte mpesa USD");
            System.out.println("3. Inviter proche");
            System.out.println("4. Balance");
            System.out.println("5. Achat produit");
            System.out.println("6. Mpesa carte visa");
            System.out.println("0. Quitter");
            System.out.print("Votre choix: ");

            int choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    menuCompte("CDF");
                    break;
                case 2:
                    menuCompte("USD");
                    break;
                case 3:
                    inviterProche();
                    break;
                case 4:
                    afficherBalance();
                    break;
                case 5:
                    achatProduit();
                    break;
                case 6:
                    mpesaCarteVisa();
                    break;
                case 0:
                    continuer = false;
                    System.out.println("Merci d'avoir utilisé M-Pesa !");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        }
    }

    private void menuCompte(String devise) {
        if (!compteActuel.getDevise().equals(devise)) {
            System.out.println("Votre compte est en " + compteActuel.getDevise() + ". Veuillez choisir le bon compte.");
            return;
        }

        System.out.println("\n=== Compte M-Pesa " + devise + " ===");
        System.out.println("1. Envoyer argent");
        System.out.println("2. Achat crédit ou forfait");
        System.out.println("3. Retirer du cash");
        System.out.println("4. Services financiers");
        System.out.print("Votre choix: ");

        int choix = scanner.nextInt();
        scanner.nextLine();

        switch (choix) {
            case 1:
                envoyerArgent();
                break;
            case 2:
                acheterCredit();
                break;
            case 3:
                retirerCash();
                break;
            case 4:
                servicesFinanciers();
                break;
            default:
                System.out.println("Choix invalide !");
        }
    }

    private void envoyerArgent() {
        System.out.print("Numéro du destinataire: ");
        String destinataire = scanner.nextLine();
        System.out.print("Montant: ");
        double montant = scanner.nextDouble();
        scanner.nextLine();

        if (ouvrierService.debiterCompte(compteActuel.getTelephone(), montant)) {
            ouvrierService.crediterCompte(destinataire, montant);
            System.out.println("Envoi de " + montant + " " + compteActuel.getDevise() + " effectué avec succès !");
        } else {
            System.out.println("Solde insuffisant !");
        }
    }

    private void acheterCredit() {
        System.out.println("1. Crédit (100 " + compteActuel.getDevise() + ")");
        System.out.println("2. Forfait journalier (200 " + compteActuel.getDevise() + ")");
        System.out.println("3. Forfait hebdomadaire (500 " + compteActuel.getDevise() + ")");
        System.out.print("Votre choix: ");
        int choix = scanner.nextInt();
        scanner.nextLine();

        double montant = 0;
        switch (choix) {
            case 1: montant = 100; break;
            case 2: montant = 200; break;
            case 3: montant = 500; break;
        }

        if (ouvrierService.debiterCompte(compteActuel.getTelephone(), montant)) {
            System.out.println("Achat effectué avec succès !");
        } else {
            System.out.println("Solde insuffisant !");
        }
    }

    private void retirerCash() {
        System.out.print("Montant à retirer: ");
        double montant = scanner.nextDouble();
        scanner.nextLine();

        if (ouvrierService.debiterCompte(compteActuel.getTelephone(), montant)) {
            System.out.println("Retrait de " + montant + " " + compteActuel.getDevise() + " effectué. Récupérez votre argent à l'agence.");
        } else {
            System.out.println("Solde insuffisant !");
        }
    }

    private void servicesFinanciers() {
        System.out.println("1. Épargne");
        System.out.println("2. Prêt");
        System.out.println("3. Assurance");
        System.out.print("Votre choix: ");
        int choix = scanner.nextInt();
        scanner.nextLine();

        switch (choix) {
            case 1:
                System.out.print("Montant à épargner: ");
                double montantEpargne = scanner.nextDouble();
                scanner.nextLine();
                if (ouvrierService.debiterCompte(compteActuel.getTelephone(), montantEpargne)) {
                    System.out.println("Épargne de " + montantEpargne + " effectuée !");
                }
                break;
            case 2:
                System.out.println("Service de prêt disponible. Contactez le 0123456789");
                break;
            case 3:
                System.out.println("Service d'assurance disponible. Contactez le 0987654321");
                break;
        }
    }

    private void inviterProche() {
        System.out.print("Numéro de téléphone de votre proche: ");
        String telephone = scanner.nextLine();
        System.out.println("Invitation envoyée à " + telephone);
    }

    private void afficherBalance() {
        compteActuel = ouvrierService.rechercherParTelephone(compteActuel.getTelephone());
        System.out.println("\n=== BALANCE ===");
        System.out.println("Votre solde: " + compteActuel.getSolde() + " " + compteActuel.getDevise());
    }

    private void achatProduit() {
        System.out.println("1. Payer facture électricité");
        System.out.println("2. Payer facture eau");
        System.out.println("3. Acheter des biens");
        System.out.print("Votre choix: ");
        int choix = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Montant: ");
        double montant = scanner.nextDouble();
        scanner.nextLine();

        if (ouvrierService.debiterCompte(compteActuel.getTelephone(), montant)) {
            System.out.println("Paiement de " + montant + " effectué avec succès !");
        } else {
            System.out.println("Solde insuffisant !");
        }
    }

    private void mpesaCarteVisa() {
        System.out.println("1. Lier carte Visa");
        System.out.println("2. Recharger depuis carte");
        System.out.print("Votre choix: ");
        int choix = scanner.nextInt();
        scanner.nextLine();

        if (choix == 2) {
            System.out.print("Montant à recharger: ");
            double montant = scanner.nextDouble();
            scanner.nextLine();
            ouvrierService.crediterCompte(compteActuel.getTelephone(), montant);
            System.out.println("Compte rechargé avec " + montant + " " + compteActuel.getDevise());
        }
    }

    public static void main(String[] args) {
        MpesaApp app = new MpesaApp();
        app.demarrer();
    }
}
