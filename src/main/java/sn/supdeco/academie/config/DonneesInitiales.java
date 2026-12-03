package sn.supdeco.academie.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import sn.supdeco.academie.entity.Role;
import sn.supdeco.academie.entity.Utilisateur;
import sn.supdeco.academie.repository.UtilisateurRepository;

@Component
@Profile("dev")
public class DonneesInitiales implements ApplicationRunner {

    private final UtilisateurRepository utilisateurs;
    private final PasswordEncoder passwordEncoder;

    public DonneesInitiales(UtilisateurRepository utilisateurs, PasswordEncoder passwordEncoder) {
        this.utilisateurs = utilisateurs;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (utilisateurs.count() > 0) {
            return;
        }
        utilisateurs.save(new Utilisateur("admin", passwordEncoder.encode("Admin#2026"), Role.ADMIN));
        utilisateurs.save(new Utilisateur("prof.ndiaye", passwordEncoder.encode("Prof#2026"), Role.ENSEIGNANT));
        utilisateurs.save(new Utilisateur("GL-2026-001", passwordEncoder.encode("Etu#2026"), Role.ETUDIANT));
    }
}