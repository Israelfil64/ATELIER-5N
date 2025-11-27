package models;

public class Macon extends Ouvrier implements ITransaction {
    private String service;

    public Macon(String id, String nom, String telephone, double solde, String devise) {
        super(id, nom, telephone, solde, devise);
    }

    @Override
    public String getType() {
        return "Service financier";
    }

    @Override
    public void effectuerTransaction() {
        System.out.println("Service financier effectué");
    }

    @Override
    public String getDetailsTransaction() {
        return "Service: " + service;
    }

    public void setService(String service) {
        this.service = service;
    }
}
