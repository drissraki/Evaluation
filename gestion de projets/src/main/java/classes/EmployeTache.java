package classes;

import jakarta.persistence.*;

@Entity
@Table(name = "employe_tache")
public class EmployeTache {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private Employe employe;

    @ManyToOne
    private Tache tache;

    public EmployeTache() {}

    public EmployeTache(Employe employe, Tache tache) {
        this.employe = employe;
        this.tache = tache;
    }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public Employe getEmploye() { return employe; }

    public void setEmploye(Employe employe) { this.employe = employe; }

    public Tache getTache() { return tache; }

    public void setTache(Tache tache) { this.tache = tache; }
}
