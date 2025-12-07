package classes;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "taches")
@NamedQueries({
    @NamedQuery(name = "Tache.prixSup1000", query = "SELECT t FROM Tache t WHERE t.prix > 1000"),
    @NamedQuery(name = "Tache.betweenDates", query = "SELECT t FROM Tache t WHERE t.dateDebutReelle BETWEEN :d1 AND :d2")
})
public class Tache {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;

    @Temporal(TemporalType.DATE)
    private Date dateDebutReelle;

    @Temporal(TemporalType.DATE)
    private Date dateFinReelle;

    private int prix;

    @ManyToOne
    private Projet projet;

    public Tache() {}

    public Tache(String nom, Date dateDebutReelle, Date dateFinReelle, int prix, Projet projet) {
        this.nom = nom;
        this.dateDebutReelle = dateDebutReelle;
        this.dateFinReelle = dateFinReelle;
        this.prix = prix;
        this.projet = projet;
    }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }

    public void setNom(String nom) { this.nom = nom; }

    public Date getDateDebutReelle() { return dateDebutReelle; }

    public void setDateDebutReelle(Date dateDebutReelle) { this.dateDebutReelle = dateDebutReelle; }

    public Date getDateFinReelle() { return dateFinReelle; }

    public void setDateFinReelle(Date dateFinReelle) { this.dateFinReelle = dateFinReelle; }

    public int getPrix() { return prix; }

    public void setPrix(int prix) { this.prix = prix; }

    public Projet getProjet() { return projet; }

    public void setProjet(Projet projet) { this.projet = projet; }

    @Override
    public String toString() {
        return "Tache [id=" + id + ", nom=" + nom + ", prix=" + prix + "]";
    }
}
