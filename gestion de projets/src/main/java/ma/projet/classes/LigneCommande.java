package ma.projet.classes;

import jakarta.persistence.*;

@Entity
@Table(name = "lignecommande")
public class LigneCommande {

    @EmbeddedId
    private LigneCommandePK ligneCommandePK;

    @Column(nullable = false)
    private int quantite;

    // Constructors
    public LigneCommande() {
    }

    public LigneCommande(Produit produit, Commande commande, int quantite) {
        this.ligneCommandePK = new LigneCommandePK(produit, commande);
        this.quantite = quantite;
    }

    // Getters and Setters
    public LigneCommandePK getLigneCommandePK() {
        return ligneCommandePK;
    }

    public void setLigneCommandePK(LigneCommandePK ligneCommandePK) {
        this.ligneCommandePK = ligneCommandePK;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    // Convenience methods
    public Produit getProduit() {
        return ligneCommandePK.getProduit();
    }

    public Commande getCommande() {
        return ligneCommandePK.getCommande();
    }

    @Override
    public String toString() {
        return "LigneCommande{" +
                "produit="
                + (ligneCommandePK != null && ligneCommandePK.getProduit() != null
                        ? ligneCommandePK.getProduit().getReference()
                        : "null")
                +
                ", commande="
                + (ligneCommandePK != null && ligneCommandePK.getCommande() != null
                        ? ligneCommandePK.getCommande().getId()
                        : "null")
                +
                ", quantite=" + quantite +
                '}';
    }
}
