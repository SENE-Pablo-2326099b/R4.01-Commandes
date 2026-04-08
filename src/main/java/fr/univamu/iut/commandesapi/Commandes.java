package fr.univamu.iut.commandesapi;

import jakarta.json.bind.annotation.JsonbDateFormat;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Représente une commande.
 * Contient l'identifiant de l'abonné, les informations de livraison, le prix total et la liste des lignes de commande.
 */
public class Commandes implements Serializable {
    /**
     * Identifiant unique de la commande.
     */
    private int id;
    
    /**
     * Identifiant unique de l'abonné ayant passé la commande.
     */
    private int abonneId;
    
    /**
     * Date et heure de passage de la commande.
     */
    @JsonbDateFormat("yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime dateCommande;
    
    /**
     * Adresse physique de livraison.
     */
    private String adresseLivraison;
    
    /**
     * Date de livraison prévue.
     */
    @JsonbDateFormat("yyyy-MM-dd")
    private LocalDate dateLivraison;
    
    /**
     * Prix total de l'ensemble de la commande.
     */
    private double prixTotal;
    
    /**
     * Liste des lignes de commande associées à cette commande.
     */
    private List<LigneCommande> lignes = new ArrayList<>();

    /**
     * Constructeur par défaut.
     */
    public Commandes() {}

    /**
     * Calcule le prix total en additionnant les prix de toutes les lignes de commande.
     */
    public void calculerPrixTotal() {
        this.prixTotal = lignes.stream()
                .mapToDouble(LigneCommande::getPrixLigne)
                .sum();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAbonneId() {
        return abonneId;
    }

    public void setAbonneId(int abonneId) {
        this.abonneId = abonneId;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(LocalDateTime dateCommande) {
        this.dateCommande = dateCommande;
    }

    public String getAdresseLivraison() {
        return adresseLivraison;
    }

    public void setAdresseLivraison(String adresseLivraison) {
        this.adresseLivraison = adresseLivraison;
    }

    public LocalDate getDateLivraison() {
        return dateLivraison;
    }

    public void setDateLivraison(LocalDate dateLivraison) {
        this.dateLivraison = dateLivraison;
    }

    public double getPrixTotal() {
        return prixTotal;
    }

    public void setPrixTotal(double prixTotal) {
        this.prixTotal = prixTotal;
    }

    public List<LigneCommande> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommande> lignes) {
        this.lignes = lignes;
    }

}