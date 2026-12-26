package com.ryanmelopd.job_tracker;

import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CandidatoEndpointTest extends BaseEndpointTest {

    @Test
    void cadastraBuscaEListaTodos() throws Exception {
        long id = criarCandidato();
        
        mvc.perform(get("/candidatos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));
        mvc.perform(get("/candidatos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void atualizaERemove() throws Exception {
        long id = criarCandidato();
        
        mvc.perform(json(put("/candidatos/{id}", id), candidatoJson("Novo nome", "ana@email.com")))
                .andExpect(status().isNoContent());
        mvc.perform(get("/candidatos/{id}", id))
                .andExpect(jsonPath("$.nome").value("Novo nome"));
        mvc.perform(delete("/candidatos/{id}", id))
                .andExpect(status().isNoContent());
        mvc.perform(get("/candidatos/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void recusaDuplicado() throws Exception {
        criarCandidato();
        
        mvc.perform(json(post("/candidatos"), candidatoJson("Outra", "ana@email.com")))
                .andExpect(status().isConflict());
    }

    @Test
    void recusaDadosInvalidos() throws Exception {
        mvc.perform(json(post("/candidatos"), "{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void retorna404QuandoNaoExiste() throws Exception {
        mvc.perform(get("/candidatos/999")).andExpect(status().isNotFound());
        mvc.perform(delete("/candidatos/999")).andExpect(status().isNotFound());
        mvc.perform(get("/candidatos/999/candidaturas")).andExpect(status().isNotFound());
    }

    @Test
    void listaCandidaturasENaoRemoveCandidatoComElas() throws Exception {
        long candidatoId = criarCandidato();
        long vagaId = criarVaga(criarEmpresa());
        criar("/candidaturas", candidaturaJson(candidatoId, vagaId));
        
        mvc.perform(get("/candidatos/{id}/candidaturas", candidatoId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
        mvc.perform(delete("/candidatos/{id}", candidatoId))
                .andExpect(status().isConflict());
    }
}
