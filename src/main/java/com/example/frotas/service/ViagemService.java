package com.example.frotas.service;

import com.example.frotas.dto.ViagemRequestDTO;
import com.example.frotas.dto.ViagemResponseDTO;
import com.example.frotas.evento.ViagemCriadaEvento;
import com.example.frotas.exception.RegraNegocioException;
import com.example.frotas.model.*;
import com.example.frotas.padrao.chain.CadeiaValidacaoViagem;
import com.example.frotas.padrao.factory.ViagemFactory;
import com.example.frotas.padrao.strategy.ContextoEstrategiaCusto;
import com.example.frotas.repository.MotoristaRepository;
import com.example.frotas.repository.RotaRepository;
import com.example.frotas.repository.VeiculoRepository;
import com.example.frotas.repository.ViagemRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ViagemService {

    private final ViagemRepository viagemRepository;
    private final VeiculoRepository veiculoRepository;
    private final MotoristaRepository motoristaRepository;
    private final RotaRepository rotaRepository;
    private final ContextoEstrategiaCusto contextoEstrategiaCusto;
    private final CadeiaValidacaoViagem cadeiaValidacaoViagem;
    private final ApplicationEventPublisher publisher;

    public ViagemService(
            ViagemRepository viagemRepository,
            VeiculoRepository veiculoRepository,
            MotoristaRepository motoristaRepository,
            RotaRepository rotaRepository,
            ContextoEstrategiaCusto contextoEstrategiaCusto,
            CadeiaValidacaoViagem cadeiaValidacaoViagem,
            ApplicationEventPublisher publisher
    ) {
        this.viagemRepository = viagemRepository;
        this.veiculoRepository = veiculoRepository;
        this.motoristaRepository = motoristaRepository;
        this.rotaRepository = rotaRepository;
        this.contextoEstrategiaCusto = contextoEstrategiaCusto;
        this.cadeiaValidacaoViagem = cadeiaValidacaoViagem;
        this.publisher = publisher;
    }

    public Page<ViagemResponseDTO> listar(Pageable pageable) {
        return viagemRepository.findAll(pageable).map(this::toDTO);
    }

    public ViagemResponseDTO buscarPorId(Long id) {
        return toDTO(viagemRepository.findById(id).orElseThrow());
    }

    public ViagemResponseDTO criar(ViagemRequestDTO dto) {
        Veiculo veiculo = veiculoRepository.findById(dto.veiculoId()).orElseThrow();
        Motorista motorista = motoristaRepository.findById(dto.motoristaId()).orElseThrow();
        Rota rota = rotaRepository.findById(dto.rotaId()).orElseThrow();

        cadeiaValidacaoViagem.validar(dto, veiculo, motorista);

        boolean conflitoVeiculo =
                viagemRepository.existsByVeiculoIdAndStatusNotAndInicioLessThanAndFimGreaterThan(
                        veiculo.getId(),
                        StatusViagem.CANCELADA,
                        dto.fim(),
                        dto.inicio()
                );

        if (conflitoVeiculo) {
            throw new RegraNegocioException("Já existe viagem para este veículo neste horário.");
        }

        boolean conflitoMotorista =
                viagemRepository.existsByMotoristaIdAndStatusNotAndInicioLessThanAndFimGreaterThan(
                        motorista.getId(),
                        StatusViagem.CANCELADA,
                        dto.fim(),
                        dto.inicio()
                );

        if (conflitoMotorista) {
            throw new RegraNegocioException("Já existe viagem para este motorista neste horário.");
        }

        double custo = contextoEstrategiaCusto.calcular(dto.tipoCusto(), rota);

        Viagem viagem = ViagemFactory.criarAgendamento(
                veiculo,
                motorista,
                rota,
                dto.inicio(),
                dto.fim(),
                custo
        );

        Viagem salva = viagemRepository.save(viagem);

        publisher.publishEvent(
                new ViagemCriadaEvento(
                        salva.getId(),
                        veiculo.getPlaca(),
                        motorista.getNome()
                )
        );

        return toDTO(salva);
    }

    public ViagemResponseDTO atualizarStatus(Long id, StatusViagem status) {
        Viagem viagem = viagemRepository.findById(id).orElseThrow();

        viagem.setStatus(status);

        if (status == StatusViagem.EM_ANDAMENTO) {
            viagem.getVeiculo().setStatus(StatusVeiculo.EM_ROTA);
        }

        if (status == StatusViagem.FINALIZADA || status == StatusViagem.CANCELADA) {
            viagem.getVeiculo().setStatus(StatusVeiculo.DISPONIVEL);
        }

        return toDTO(viagemRepository.save(viagem));
    }

    public void excluir(Long id) {
        viagemRepository.deleteById(id);
    }

    private ViagemResponseDTO toDTO(Viagem viagem) {
        return new ViagemResponseDTO(
                viagem.getId(),
                viagem.getVeiculo().getPlaca(),
                viagem.getMotorista().getNome(),
                viagem.getRota().getOrigem(),
                viagem.getRota().getDestino(),
                viagem.getInicio(),
                viagem.getFim(),
                viagem.getStatus(),
                viagem.getCustoEstimado()
        );
    }
}