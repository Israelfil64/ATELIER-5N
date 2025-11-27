package models;

public class Plombier extends Ouvrier implements ITransaction {
    private String destinataire;
    private double montant;

    public Plombier(String id, String nom, String telephone, double solde, String devise) {
        super(id, nom, telephone, solde, devise);
    }

    @Override
    public String getType() {
        return "Envoi d'argent";
    }

    @Override
    public void effectuerTransaction() {
        System.out.println("Transaction d'envoi effectuée");
    }

    @Override
    public String getDetailsTransaction() {
        return "Envoi de " + montant + " " + devise + " à " + destinataire;
    }

    public void setDestinataire(String destinataire) {
        this.destinataire = destinataire;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }
}
