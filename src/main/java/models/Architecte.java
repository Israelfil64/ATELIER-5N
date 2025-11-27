package models;

public class Architecte extends Ouvrier implements ITransaction {
    private String typeForfait;

    public Architecte(String id, String nom, String telephone, double solde, String devise) {
        super(id, nom, telephone, solde, devise);
    }

    @Override
    public String getType() {
        return "Achat crédit/forfait";
    }

    @Override
    public void effectuerTransaction() {
        System.out.println("Achat de forfait effectué");
    }

    @Override
    public String getDetailsTransaction() {
        return "Achat de forfait: " + typeForfait;
    }

    public void setTypeForfait(String typeForfait) {
        this.typeForfait = typeForfait;
    }
}
