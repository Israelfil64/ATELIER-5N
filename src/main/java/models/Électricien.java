package models;

public class Electricien extends Ouvrier implements ITransaction {
    private double montantRetrait;

    public Electricien(String id, String nom, String telephone, double solde, String devise) {
        super(id, nom, telephone, solde, devise);
    }

    @Override
    public String getType() {
        return "Retrait cash";
    }

    @Override
    public void effectuerTransaction() {
        System.out.println("Retrait effectué");
    }

    @Override
    public String getDetailsTransaction() {
        return "Retrait de " + montantRetrait + " " + devise;
    }

    public void setMontantRetrait(double montantRetrait) {
        this.montantRetrait = montantRetrait;
    }
}
