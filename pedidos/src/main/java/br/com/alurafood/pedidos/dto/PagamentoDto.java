package br.com.alurafood.pedidos.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;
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
                           StatusPagamento status,
                           @NotNull
                           Long pedidoId,
                           @NotNull
                           Long formaDePagamentoId) {
}
