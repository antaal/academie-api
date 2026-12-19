package sn.supdeco.academie.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
@Transactional
class CoursControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private String obtenirJeton(String username, String motDePasse) throws Exception {
        String corps = objectMapper.writeValueAsString(
                java.util.Map.of("username", username, "motDePasse", motDePasse));

        String reponse = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corps))
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode noeud = objectMapper.readTree(reponse);
        return noeud.get("accessToken").asText();
    }

    @Test
    void listerCoursSansJeton_retourne401() throws Exception {
        mockMvc.perform(get("/api/cours"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void listerCoursAvecJetonValide_retourne200() throws Exception {
        String jeton = obtenirJeton("admin", "Admin#2026");

        mockMvc.perform(get("/api/cours")
                        .header("Authorization", "Bearer " + jeton))
                .andExpect(status().isOk());
    }

    @Test
    void creerCoursAvecRoleEtudiant_retourne403() throws Exception {
        String jeton = obtenirJeton("GL-2026-001", "Etu#2026");

        String corps = """
                {"code":"GL999","intitule":"Cours Test","credits":5}
                """;

        mockMvc.perform(post("/api/cours")
                        .header("Authorization", "Bearer " + jeton)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corps))
                .andExpect(status().isForbidden());
    }

    @Test
    void creerCoursAvecRoleAdmin_retourne201() throws Exception {
        String jeton = obtenirJeton("admin", "Admin#2026");

        String corps = """
                {"code":"GL901","intitule":"Cours Cree Par Test","credits":5}
                """;

        mockMvc.perform(post("/api/cours")
                        .header("Authorization", "Bearer " + jeton)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corps))
                .andExpect(status().isCreated());
    }

    @Test
    void creerCoursAvecCodeDejaExistant_retourne409() throws Exception {
        String jeton = obtenirJeton("admin", "Admin#2026");

        String corps = """
                {"code":"GL902","intitule":"Premier Cours","credits":5}
                """;

        mockMvc.perform(post("/api/cours")
                        .header("Authorization", "Bearer " + jeton)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corps))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/cours")
                        .header("Authorization", "Bearer " + jeton)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corps))
                .andExpect(status().isConflict());
    }

    @Test
    void creerCoursAvecCodeManquant_retourne400() throws Exception {
        String jeton = obtenirJeton("admin", "Admin#2026");

        String corps = """
                {"intitule":"Cours Sans Code","credits":5}
                """;

        mockMvc.perform(post("/api/cours")
                        .header("Authorization", "Bearer " + jeton)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corps))
                .andExpect(status().isBadRequest());
    }

    @Test
    void trouverCoursInexistant_retourne404() throws Exception {
        String jeton = obtenirJeton("admin", "Admin#2026");

        mockMvc.perform(get("/api/cours/99999")
                        .header("Authorization", "Bearer " + jeton))
                .andExpect(status().isNotFound());
    }
    @Test
    void trouverCoursExistant_retourne200AvecLesDonnees() throws Exception {
        String jeton = obtenirJeton("admin", "Admin#2026");

        String corps = """
                {"code":"GL903","intitule":"Cours Pour Lecture","credits":4}
                """;

        String reponseCreation = mockMvc.perform(post("/api/cours")
                        .header("Authorization", "Bearer " + jeton)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corps))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode coursCree = objectMapper.readTree(reponseCreation);
        long id = coursCree.get("id").asLong();

        mockMvc.perform(get("/api/cours/" + id)
                        .header("Authorization", "Bearer " + jeton))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("GL903"));
    }
}