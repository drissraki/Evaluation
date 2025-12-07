package classes;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "projets")
public class Projet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;

    @Temporal(TemporalType.DATE)
    private Date dateDebut;

    @OneToMany(mappedBy = "projet")
    private List<Tache> taches;

    public Projet() {}

    public Projet(String nom, Date dateDebut) {
        this.nom = nom;
        this.dateDebut = dateDebut;
    }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }

    public void setNom(String nom) { this.nom = nom; }

    public Date getDateDebut() { return dateDebut; }

    public void setDateDebut(Date dateDebut) { this.dateDebut = dateDebut; }

    public List<Tache> getTaches() { return taches; }

    public void setTaches(List<Tache> taches) { this.taches = taches; }

    @Override
    public String toString() {
        return "Projet [id=" + id + ", nom=" + nom + ", dateDebut=" + dateDebut + "]";
    }
}
