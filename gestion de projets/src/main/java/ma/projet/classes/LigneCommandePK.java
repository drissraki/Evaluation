package ma.projet.classes;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class LigneCommandePK implements Serializable {

    @ManyToOne
    @JoinColumn(name = "produit_id", nullable = false)
    private Produit produit;

    @ManyToOne
    @JoinColumn(name = "commande_id", nullable = false)
    private Commande commande;

    // Constructors
    public LigneCommandePK() {
    }

    public LigneCommandePK(Produit produit, Commande commande) {
        this.produit = produit;
        this.commande = commande;
    }

    // Getters and Setters
    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        LigneCommandePK that = (LigneCommandePK) o;
        return Objects.equals(produit, that.produit) &&
                Objects.equals(commande, that.commande);
    }

    @Override
    public int hashCode() {
        return Objects.hash(produit, commande);
    }
}
