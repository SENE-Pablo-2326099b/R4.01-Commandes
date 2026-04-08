package fr.univamu.iut.commandesapi;

/**
 * Représente une ligne d'une commande.
 * Contient les détails du menu, la quantité et le prix calculé pour cette ligne.
 */
public class LigneCommande {
    /**
     * Identifiant unique de cette ligne de commande.
     */
    private int id;
    
    /**
     * Identifiant unique du menu sélectionné.
     */
    private int menuId;
    
    /**
     * Nom du menu sélectionné.
     */
    private String menuNom;
    
    /**
     * Quantité de ce menu commandée.
     */
    private int quantite;
    
    /**
     * Prix unitaire du menu sélectionné.
     */
    private double prixUnitaire;
    
    /**
     * Prix total de cette ligne (quantité × prix unitaire).
     */
    private double prixLigne;

    /**
     * Constructeur par défaut.
     */
    public LigneCommande() {}

    /**
     * Calcule le prix total de cette ligne à partir de la quantité et du prix unitaire.
     */
    public void calculerSousTotal() {
        this.prixLigne = this.quantite * this.prixUnitaire;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public String getMenuNom() {
        return menuNom;
    }

    public void setMenuNom(String menuNom) {
        this.menuNom = menuNom;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public double getPrixLigne() {
        return prixLigne;
    }

    public void setPrixLigne(double prixLigne) {
        this.prixLigne = prixLigne;
    }

}