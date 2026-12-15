package sn.supdeco.academie.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import sn.supdeco.academie.entity.*;
import sn.supdeco.academie.repository.*;

@Component
@Profile("dev")
public class DonneesInitiales implements ApplicationRunner {

    private final UtilisateurRepository utilisateurs;
    private final FiliereRepository filieres;
    private final CoursRepository cours;
    private final EtudiantRepository etudiants;
    private final PasswordEncoder passwordEncoder;

    public DonneesInitiales(UtilisateurRepository utilisateurs, FiliereRepository filieres,
                            CoursRepository cours, EtudiantRepository etudiants,
                            PasswordEncoder passwordEncoder) {
        this.utilisateurs = utilisateurs;
        this.filieres = filieres;
        this.cours = cours;
        this.etudiants = etudiants;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (filieres.count() > 0) {
            return;
        }

        Filiere gl = new Filiere();
        gl.setCode("GL");
        gl.setLibelle("Génie Logiciel");
        filieres.save(gl);

        Etudiant moussa = new Etudiant();
        moussa.setMatricule("GL-2026-001");
        moussa.setNom("Diallo");
        moussa.setPrenom("Moussa");
        moussa.setEmail("moussa.diallo@supdeco.sn");
        moussa.setFiliere(gl);
        etudiants.save(moussa);

        if (utilisateurs.count() == 0) {
            utilisateurs.save(new Utilisateur("admin", passwordEncoder.encode("Admin#2026"), Role.ADMIN));
            utilisateurs.save(new Utilisateur("prof.ndiaye", passwordEncoder.encode("Prof#2026"), Role.ENSEIGNANT));
            utilisateurs.save(new Utilisateur("GL-2026-001", passwordEncoder.encode("Etu#2026"), Role.ETUDIANT));
        }
    }
}