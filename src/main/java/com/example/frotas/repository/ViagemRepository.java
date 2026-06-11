package com.example.frotas.repository;

import com.example.frotas.model.StatusViagem;
import com.example.frotas.model.Viagem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface ViagemRepository extends JpaRepository<Viagem, Long> {

    boolean existsByVeiculoIdAndStatusNotAndInicioLessThanAndFimGreaterThan(
            Long veiculoId,
            StatusViagem status,
            LocalDateTime fim,
            LocalDateTime inicio
    );

    boolean existsByMotoristaIdAndStatusNotAndInicioLessThanAndFimGreaterThan(
            Long motoristaId,
            StatusViagem status,
            LocalDateTime fim,
            LocalDateTime inicio
    );
}