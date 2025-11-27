package services;

import models.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class OuvrierService {
    private List<Ouvrier> ouvriers;
    private static final String FICHIER_TXT = "ouvriers.txt";
    private static final String FICHIER_JSON = "ouvriers.json";
    private Gson gson;

    public OuvrierService() {
        this.ouvriers = new ArrayList<>();
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        chargerDonnees();
    }

    // CREATE
    public void creerOuvrier(Ouvrier ouvrier) {
        ouvriers.add(ouvrier);
        sauvegarderDonnees();
        System.out.println("Compte créé avec succès !");
    }

    // READ
    public List<Ouvrier> lireOuvriers() {
        return new ArrayList<>(ouvriers);
    }

    public Ouvrier rechercherParId(String id) {
        for (Ouvrier ouvrier : ouvriers) {
            if (ouvrier.getId().equals(id)) {
                return ouvrier;
            }
        }
        return null;
    }

    public Ouvrier rechercherParTelephone(String telephone) {
        for (Ouvrier ouvrier : ouvriers) {
            if (ouvrier.getTelephone().equals(telephone)) {
                return ouvrier;
            }
        }
        return null;
    }

    // UPDATE
    public void modifierOuvrier(String id, Ouvrier nouvelOuvrier) {
        for (int i = 0; i < ouvriers.size(); i++) {
            if (ouvriers.get(i).getId().equals(id)) {
                ouvriers.set(i, nouvelOuvrier);
                sauvegarderDonnees();
                System.out.println("Compte modifié avec succès !");
                return;
            }
        }
        System.out.println("Compte non trouvé !");
    }

    public void crediterCompte(String telephone, double montant) {
        Ouvrier ouvrier = rechercherParTelephone(telephone);
        if (ouvrier != null) {
            ouvrier.setSolde(ouvrier.getSolde() + montant);
            sauvegarderDonnees();
        }
    }

    public boolean debiterCompte(String telephone, double montant) {
        Ouvrier ouvrier = rechercherParTelephone(telephone);
        if (ouvrier != null && ouvrier.getSolde() >= montant) {
            ouvrier.setSolde(ouvrier.getSolde() - montant);
            sauvegarderDonnees();
            return true;
        }
        return false;
    }

    // DELETE
    public void supprimerOuvrier(String id) {
        ouvriers.removeIf(ouvrier -> ouvrier.getId().equals(id));
        sauvegarderDonnees();
        System.out.println("Compte supprimé avec succès !");
    }

    // Sauvegarde dans .txt et .json
    private void sauvegarderDonnees() {
        sauvegarderTxt();
        sauvegarderJson();
    }

    private void sauvegarderTxt() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FICHIER_TXT))) {
            for (Ouvrier ouvrier : ouvriers) {
                writer.println(ouvrier.toString());
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde TXT: " + e.getMessage());
        }
    }

    private void sauvegarderJson() {
        try (FileWriter writer = new FileWriter(FICHIER_JSON)) {
            gson.toJson(ouvriers, writer);
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde JSON: " + e.getMessage());
        }
    }

    private void chargerDonnees() {
        File jsonFile = new File(FICHIER_JSON);
        if (jsonFile.exists()) {
            try (FileReader reader = new FileReader(FICHIER_JSON)) {
                List<Ouvrier> chargees = gson.fromJson(reader, new TypeToken<List<Ouvrier>>(){}.getType());
                if (chargees != null) {
                    ouvriers = chargees;
                }
            } catch (IOException e) {
                System.out.println("Erreur lors du chargement: " + e.getMessage());
            }
        }
    }
}
