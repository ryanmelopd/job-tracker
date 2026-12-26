package com.ryanmelopd.job_tracker;

import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class VagaEndpointTest extends BaseEndpointTest {

    @Test
    void publicaComoAbertaEBusca() throws Exception {
        long id = criarVaga(criarEmpresa());
        
        mvc.perform(get("/vagas/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ABERTA"))
                .andExpect(jsonPath("$.titulo").value("Dev Java"));
    }

    @Test
    void filtraPorNivelStatusEModalidade() throws Exception {
        long empresaId = criarEmpresa();
        criarVaga(empresaId);
        criar("/vagas", vagaJson("Tech Lead", "SENIOR", empresaId));
        
        mvc.perform(get("/vagas")).andExpect(jsonPath("$.length()").value(2));
        mvc.perform(get("/vagas?nivel=SENIOR&status=ABERTA&modalidade=REMOTO"))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].titulo").value("Tech Lead"));
        mvc.perform(get("/vagas?status=FECHADA"))
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void atualizaEFecha() throws Exception {
        long empresaId = criarEmpresa();
        long id = criarVaga(empresaId);
        
        mvc.perform(json(put("/vagas/{id}", id), vagaJson("Dev Kotlin", "PLENO", empresaId)))
                .andExpect(status().isNoContent());
        mvc.perform(patch("/vagas/{id}/fechar", id))
                .andExpect(status().isNoContent());
        mvc.perform(get("/vagas/{id}", id))
                .andExpect(jsonPath("$.titulo").value("Dev Kotlin"))
                .andExpect(jsonPath("$.status").value("FECHADA"));
    }

    @Test
    void listaCandidaturasDaVaga() throws Exception {
        long vagaId = criarVaga(criarEmpresa());
        criar("/candidaturas", candidaturaJson(criarCandidato(), vagaId));
        
        mvc.perform(get("/vagas/{id}/candidaturas", vagaId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void recusaPedidosInvalidos() throws Exception {
        mvc.perform(json(post("/vagas"), "{}")).andExpect(status().isBadRequest());
        mvc.perform(json(post("/vagas"), vagaJson("Dev", "JUNIOR", 999))).andExpect(status().isNotFound());
        mvc.perform(get("/vagas?nivel=XYZ")).andExpect(status().isBadRequest());
        mvc.perform(get("/vagas/999")).andExpect(status().isNotFound());
    }
}
