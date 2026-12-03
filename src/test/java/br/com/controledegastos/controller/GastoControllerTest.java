package br.com.controledegastos.controller;

import br.com.controledegastos.model.Gasto;
import br.com.controledegastos.repository.GastoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class GastoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private GastoRepository repository;

    @Test
    void deveExibirPaginaDeGastos() throws Exception {
        mockMvc.perform(get("/gastos"))
                .andExpect(status().isOk())
                .andExpect(view().name("gastos/index"))
                .andExpect(content().string(containsString("Controle de Gastos")));
    }

    @Test
    void deveCadastrarGastoEDevolverTabelaAtualizada() throws Exception {
        long antes = repository.count();

        mockMvc.perform(post("/gastos")
                        .param("descricao", "Mercado")
                        .param("valor", "150.50")
                        .param("data", "2026-12-01"))
                .andExpect(status().isOk())
                .andExpect(view().name("gastos/index :: tabela-gastos"))
                .andExpect(content().string(containsString("Mercado")))
                .andExpect(content().string(containsString("R$ 150,50")))
                .andExpect(content().string(containsString("01/12/2026")));

        assertThat(repository.count()).isEqualTo(antes + 1);
    }

    @Test
    void deveExcluirGastoEDevolverTabelaAtualizada() throws Exception {
        Gasto gasto = repository.save(
                new Gasto("Farmácia", new BigDecimal("45.90"), LocalDate.of(2026, 12, 2)));

        mockMvc.perform(delete("/gastos/{id}", gasto.getId()))
                .andExpect(status().isOk())
                .andExpect(view().name("gastos/index :: tabela-gastos"));

        assertThat(repository.existsById(gasto.getId())).isFalse();
    }

    @Test
    void deveSomarOTotalDosGastos() throws Exception {
        repository.deleteAll();
        repository.save(new Gasto("Luz", new BigDecimal("100.00"), LocalDate.of(2026, 12, 1)));
        repository.save(new Gasto("Água", new BigDecimal("50.25"), LocalDate.of(2026, 12, 2)));

        mockMvc.perform(get("/gastos"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("R$ 150,25")));
    }
}
