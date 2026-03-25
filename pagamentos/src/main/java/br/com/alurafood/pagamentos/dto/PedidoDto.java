package br.com.alurafood.pagamentos.dto;

import java.util.List;

public record PedidoDto(List<ItemDoPedidoDto> itens) {
}
