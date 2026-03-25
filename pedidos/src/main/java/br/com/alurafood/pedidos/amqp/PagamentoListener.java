package br.com.alurafood.pedidos.amqp;

import br.com.alurafood.pedidos.dto.PagamentoDto;
import br.com.alurafood.pedidos.dto.StatusPagamento;
import br.com.alurafood.pedidos.model.Status;
import br.com.alurafood.pedidos.service.PedidoService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class PagamentoListener {

    private final PedidoService service;

    public PagamentoListener(PedidoService service) {
        this.service = service;
    }

    @RabbitListener(queues = "pagamentos.detalhes-pedido")
    public void receberMensagem(@Payload PagamentoDto pagamento) {
        System.out.printf("""
                Mensagem recebida:
                Dados de pagamento
                Id: %s
                Nº pedido: %s
                Valor: %s
                Status: %s
                %n""", pagamento.id(), pagamento.pedidoId(), pagamento.valor(), pagamento.status());

        if (pagamento.status() == StatusPagamento.CONFIRMADO) {
            service.aprovaPagamentoPedido(pagamento.pedidoId());
        }

    }
}
