package fr.univamu.iut.commandesapi;

import jakarta.json.bind.annotation.JsonbProperty;

/**
 * Objet de transfert de données représentant un menu.
 * Utilisé pour récupérer les détails d'un menu depuis le service des menus.
 */
public class MenuBD {
    /**
     * Identifiant du menu.
     */
    private int id;
    private String nom;
    
    /**
     * Prix total du menu.
     */
    @JsonbProperty("prixTotal")
    private double prixTotal;

    public MenuBD() {}
    public String getNom() {
        return nom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrixTotal() {
        return prixTotal;
    }

    public void setPrixTotal(double prixTotal) {
        this.prixTotal = prixTotal;
    }

}
