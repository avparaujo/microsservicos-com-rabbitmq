package br.com.alurafood.pagamentos.service;

import br.com.alurafood.pagamentos.dto.PagamentoDto;
import br.com.alurafood.pagamentos.http.PedidoClient;
import br.com.alurafood.pagamentos.model.Pagamento;
import br.com.alurafood.pagamentos.model.Status;
import br.com.alurafood.pagamentos.repository.PagamentoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PagamentoService{

    private final PagamentoRepository pagamentoRepository;
    private final PedidoClient pedido;

    public PagamentoService(PagamentoRepository pagamentoRepository, PedidoClient pedido) {
        this.pagamentoRepository = pagamentoRepository;
        this.pedido = pedido;
    }

    public Page<PagamentoDto> obterPagamentos(Pageable paginacao) {
        return pagamentoRepository.findAll(paginacao).map(PagamentoDto::new);
    }

    public PagamentoDto obterPagamentoPorId(Long id) {
        return pagamentoRepository
                .findById(id)
                .map(PagamentoDto::new)
                .orElseThrow(EntityNotFoundException::new);
    }

    public PagamentoDto criarPagamento(PagamentoDto dto) {
        Pagamento pagamento = new Pagamento(dto);
        pagamento.setStatus(Status.CRIADO);
        pagamentoRepository.save(pagamento);

        return new PagamentoDto(pagamento);
    }

    public PagamentoDto atualizarPagamento(Long id, PagamentoDto dto) {
        Pagamento pagamento = new Pagamento(dto);
        pagamento.setId(id);
        pagamentoRepository.save(pagamento);
        return new PagamentoDto(pagamento);
    }

    public void excluirPagamento(Long id) {
        pagamentoRepository.deleteById(id);
    }

    public PagamentoDto confirmarPagamento(Long id){
        Pagamento pagamento = pagamentoRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        pagamento.setStatus(Status.CONFIRMADO);
        pagamentoRepository.save(pagamento);
        return new PagamentoDto(pagamento);
    }
}
