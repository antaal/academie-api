package sn.supdeco.academie.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "utilisateurs")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "mot_de_passe", nullable = false, length = 100)
    private String motDePasse;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Column(nullable = false)
    private boolean actif = true;

    protected Utilisateur() { }

    public Utilisateur(String username, String motDePasse, Role role) {
        this.username = username;
        this.motDePasse = motDePasse;
        this.role = role;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getMotDePasse() { return motDePasse; }
    public Role getRole() { return role; }
    public boolean isActif() { return actif; }
}