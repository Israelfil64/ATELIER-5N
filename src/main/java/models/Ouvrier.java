package models;

import java.io.Serializable;

public abstract class Ouvrier implements Serializable {
    protected String id;
    protected String nom;
    protected String telephone;
    protected double solde;
    protected String devise;

    public Ouvrier(String id, String nom, String telephone, double solde, String devise) {
        this.id = id;
        this.nom = nom;
        this.telephone = telephone;
        this.solde = solde;
        this.devise = devise;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public String getDevise() {
        return devise;
    }

    public void setDevise(String devise) {
        this.devise = devise;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return "ID: " + id + ", Nom: " + nom + ", Tel: " + telephone + 
               ", Solde: " + solde + " " + devise + ", Type: " + getType();
    }
}
