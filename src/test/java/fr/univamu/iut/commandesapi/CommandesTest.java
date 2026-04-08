package fr.univamu.iut.commandesapi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandesTest {

    @Test
    void calculerSousTotalDoitCalculerLeBonMontant() {
        LigneCommande ligne = new LigneCommande();
        ligne.setPrixUnitaire(10.0);
        ligne.setQuantite(3);

        ligne.calculerSousTotal();

        assertEquals(30.0, ligne.getPrixLigne(), 0.001);
    }

    @Test
    void calculerPrixTotalDoitAdditionnerLesLignes() {
        LigneCommande ligne1 = new LigneCommande();
        ligne1.setPrixUnitaire(10.0);
        ligne1.setQuantite(3);
        ligne1.calculerSousTotal();

        LigneCommande ligne2 = new LigneCommande();
        ligne2.setPrixUnitaire(5.0);
        ligne2.setQuantite(2);
        ligne2.calculerSousTotal();

        Commandes commandes = new Commandes();
        commandes.getLignes().add(ligne1);
        commandes.getLignes().add(ligne2);

        commandes.calculerPrixTotal();

        assertEquals(40.0, commandes.getPrixTotal(), 0.001);
    }
}

