package br.com.controledegastos.repository;

import br.com.controledegastos.model.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GastoRepository extends JpaRepository<Gasto, Long> {

    // RF02: lista os gastos em ordem cronológica
    List<Gasto> findAllByOrderByDataAscIdAsc();
}
