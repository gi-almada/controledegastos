package br.com.controledegastos.controller;

import br.com.controledegastos.model.Gasto;
import br.com.controledegastos.repository.GastoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/gastos")
public class GastoController {

    private static final String FRAGMENTO_TABELA = "gastos/index :: tabela-gastos";

    private final GastoRepository repository;

    public GastoController(GastoRepository repository) {
        this.repository = repository;
    }

    // RF02: página completa com o formulário e a tabela
    @GetMapping
    public String listar(Model model) {
        carregarGastos(model);
        return "gastos/index";
    }

    // RF01: salva o gasto e devolve só a tabela atualizada para o HTMX
    @PostMapping
    public String criar(@ModelAttribute Gasto gasto, Model model) {
        repository.save(gasto);
        carregarGastos(model);
        return FRAGMENTO_TABELA;
    }

    // RF03: exclui o gasto e devolve só a tabela atualizada para o HTMX
    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Long id, Model model) {
        repository.deleteById(id);
        carregarGastos(model);
        return FRAGMENTO_TABELA;
    }

    private void carregarGastos(Model model) {
        List<Gasto> gastos = repository.findAllByOrderByDataAscIdAsc();
        BigDecimal total = gastos.stream()
                .map(Gasto::getValor)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        model.addAttribute("gastos", gastos);
        model.addAttribute("total", total);
    }
}
