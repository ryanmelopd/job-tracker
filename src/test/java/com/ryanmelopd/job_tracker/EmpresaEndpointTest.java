package com.ryanmelopd.job_tracker;

import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class EmpresaEndpointTest extends BaseEndpointTest {

    @Test
    void cadastraBuscaEListaTodos() throws Exception {
        long id = criarEmpresa();
        
        mvc.perform(get("/empresas/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));
        mvc.perform(get("/empresas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void atualizaERemove() throws Exception {
        long id = criarEmpresa();
        
        mvc.perform(json(put("/empresas/{id}", id), empresaJson("Novo nome", "111")))
                .andExpect(status().isNoContent());
        mvc.perform(get("/empresas/{id}", id))
                .andExpect(jsonPath("$.nome").value("Novo nome"));
        mvc.perform(delete("/empresas/{id}", id))
                .andExpect(status().isNoContent());
        mvc.perform(get("/empresas/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void recusaDuplicado() throws Exception {
        criarEmpresa();
        
        mvc.perform(json(post("/empresas"), empresaJson("Outra", "111")))
                .andExpect(status().isConflict());
    }

    @Test
    void recusaDadosInvalidos() throws Exception {
        mvc.perform(json(post("/empresas"), "{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void retorna404QuandoNaoExiste() throws Exception {
        mvc.perform(get("/empresas/999")).andExpect(status().isNotFound());
        mvc.perform(delete("/empresas/999")).andExpect(status().isNotFound());
        mvc.perform(get("/empresas/999/vagas")).andExpect(status().isNotFound());
    }

    @Test
    void listaVagasENaoRemoveEmpresaComVagas() throws Exception {
        long empresaId = criarEmpresa();
        criarVaga(empresaId);
        
        mvc.perform(get("/empresas/{id}/vagas", empresaId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
        mvc.perform(delete("/empresas/{id}", empresaId))
                .andExpect(status().isConflict());
    }
}
