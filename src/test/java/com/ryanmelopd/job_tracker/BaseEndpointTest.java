package com.ryanmelopd.job_tracker;

import com.jayway.jsonpath.JsonPath;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// @Transactional desfaz os dados ao fim de cada teste
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
abstract class BaseEndpointTest {

    @Autowired
    protected MockMvc mvc;

    protected MockHttpServletRequestBuilder json(MockHttpServletRequestBuilder request, String body) {
        return request.contentType(MediaType.APPLICATION_JSON).content(body);
    }

    protected long criar(String rota, String body) throws Exception {
        String resposta = mvc.perform(json(post(rota), body))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return ((Number) JsonPath.read(resposta, "$.id")).longValue();
    }

    protected String empresaJson(String nome, String cnpj) {
        return """
                {"nome":"%s","cnpj":"%s","email":"rh@acme.com","site":"https://acme.com","cidade":"Curitiba","setor":"TI"}
                """.formatted(nome, cnpj);
    }

    protected String candidatoJson(String nome, String email) {
        return """
                {"nome":"%s","email":"%s","telefone":"43999999999","cidade":"Londrina","resumo":"Dev Java"}
                """.formatted(nome, email);
    }

    protected String vagaJson(String titulo, String nivel, long empresaId) {
        return """
                {"titulo":"%s","descricao":"Backend","modalidade":"REMOTO","nivel":"%s","empresaId":%d}
                """.formatted(titulo, nivel, empresaId);
    }

    protected String candidaturaJson(long candidatoId, long vagaId) {
        return """
                {"candidatoId":%d,"vagaId":%d}
                """.formatted(candidatoId, vagaId);
    }

    protected long criarEmpresa() throws Exception {
        return criar("/empresas", empresaJson("Acme", "111"));
    }

    protected long criarCandidato() throws Exception {
        return criar("/candidatos", candidatoJson("Ana", "ana@email.com"));
    }

    protected long criarVaga(long empresaId) throws Exception {
        return criar("/vagas", vagaJson("Dev Java", "JUNIOR", empresaId));
    }
}
