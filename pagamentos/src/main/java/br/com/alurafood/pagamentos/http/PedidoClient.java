package br.com.alurafood.pagamentos.http;

import br.com.alurafood.pagamentos.dto.PedidoDto;
import br.com.alurafood.pagamentos.model.Pagamento;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient("pedidos-ms")
public interface PedidoClient {
    @RequestMapping(method = RequestMethod.PUT, value = "/pedidos/{id}/pago")
    void pagamento(@PathVariable("id") Long id);

    @RequestMapping(method = RequestMethod.GET, value = "/pedidos/{id}")
    PedidoDto getPedido(@PathVariable("id") Long id);

}
