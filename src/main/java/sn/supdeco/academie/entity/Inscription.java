package sn.supdeco.academie.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "inscriptions",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"etudiant_id", "cours_id", "annee_universitaire"}))
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cours_id")
    private Cours cours;

    @Column(name = "annee_universitaire", nullable = false, length = 9)
    private String anneeUniversitaire;

    @Column(precision = 4, scale = 2)
    private BigDecimal note;

    protected Inscription() { }

    public Inscription(Etudiant etudiant, Cours cours, String anneeUniversitaire) {
        this.etudiant = etudiant;
        this.cours = cours;
        this.anneeUniversitaire = anneeUniversitaire;
    }

    public Long getId() { return id; }
    public Etudiant getEtudiant() { return etudiant; }
    public Cours getCours() { return cours; }
    public String getAnneeUniversitaire() { return anneeUniversitaire; }
    public BigDecimal getNote() { return note; }
    public void setNote(BigDecimal note) { this.note = note; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Inscription other)) return false;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() { return getClass().hashCode(); }
}