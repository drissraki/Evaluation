package classes;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "employes")
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;
    private String poste;

    @OneToMany(mappedBy = "employe")
    private List<EmployeTache> employeTaches;

    // ----- Constructeurs -----
    public Employe() {}

    public Employe(String nom, String poste) {
        this.nom = nom;
        this.poste = poste;
    }

    // ----- Getters/Setters -----
    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }

    public void setNom(String nom) { this.nom = nom; }

    public String getPoste() { return poste; }

    public void setPoste(String poste) { this.poste = poste; }

    public List<EmployeTache> getEmployeTaches() { return employeTaches; }

    public void setEmployeTaches(List<EmployeTache> employeTaches) {
        this.employeTaches = employeTaches;
    }

    @Override
    public String toString() {
        return "Employe [id=" + id + ", nom=" + nom + ", poste=" + poste + "]";
    }
}
