package com.ryanmelopd.job_tracker;

import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CandidaturaEndpointTest extends BaseEndpointTest {

    @Test
    void registraBuscaEListaTodas() throws Exception {
        long id = criar("/candidaturas", candidaturaJson(criarCandidato(), criarVaga(criarEmpresa())));
        
        mvc.perform(get("/candidaturas/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ENVIADA"));
        mvc.perform(get("/candidaturas"))
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void atualizaStatusMasNaoVoltaParaEnviada() throws Exception {
        long id = criar("/candidaturas", candidaturaJson(criarCandidato(), criarVaga(criarEmpresa())));
        
        mvc.perform(json(patch("/candidaturas/{id}/status", id), "{\"status\":\"ENTREVISTA\"}"))
                .andExpect(status().isNoContent());
        mvc.perform(json(patch("/candidaturas/{id}/status", id), "{\"status\":\"ENVIADA\"}"))
                .andExpect(status().isConflict());
        mvc.perform(get("/candidaturas/{id}", id))
                .andExpect(jsonPath("$.status").value("ENTREVISTA"));
    }

    @Test
    void cancela() throws Exception {
        long id = criar("/candidaturas", candidaturaJson(criarCandidato(), criarVaga(criarEmpresa())));
        
        mvc.perform(delete("/candidaturas/{id}", id)).andExpect(status().isNoContent());
        mvc.perform(get("/candidaturas/{id}", id)).andExpect(status().isNotFound());
    }

    @Test
    void recusaCandidaturaRepetida() throws Exception {
        String body = candidaturaJson(criarCandidato(), criarVaga(criarEmpresa()));
        criar("/candidaturas", body);
        
        mvc.perform(json(post("/candidaturas"), body)).andExpect(status().isConflict());
    }

    @Test
    void recusaVagaFechada() throws Exception {
        long candidatoId = criarCandidato();
        long vagaId = criarVaga(criarEmpresa());
        mvc.perform(patch("/vagas/{id}/fechar", vagaId)).andExpect(status().isNoContent());
        
        mvc.perform(json(post("/candidaturas"), candidaturaJson(candidatoId, vagaId)))
                .andExpect(status().isConflict());
    }

    @Test
    void recusaPedidosInvalidos() throws Exception {
        mvc.perform(json(post("/candidaturas"), "{}")).andExpect(status().isBadRequest());
        mvc.perform(json(post("/candidaturas"), candidaturaJson(999, 999))).andExpect(status().isNotFound());
    }
}
