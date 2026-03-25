package br.com.alurafood.pagamentos.dto;

import br.com.alurafood.pagamentos.model.Pagamento;
import br.com.alurafood.pagamentos.model.Status;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PagamentoDto(Long id,
                           @NotNull
                           @Positive
                           BigDecimal valor,
                           @Size(max = 100)
                           String nome,
                           @Size(max = 19)
                           String numero,
                           @Size(max = 7)
                           String expiracao,
                           @Size(min = 3, max = 3)
                           String codigo,
                           Status status,
                           @NotNull
                           Long pedidoId,
                           @NotNull
                           Long formaDePagamentoId) {

    public PagamentoDto(Pagamento pagamento) {
        this(pagamento.getId(),
                pagamento.getValor(),
                pagamento.getNome(),
                pagamento.getNumero(),
                pagamento.getExpiracao(),
                pagamento.getCodigo(),
                pagamento.getStatus(),
                pagamento.getPedidoId(),
                pagamento.getFormaDePagamentoId());
    }
}
