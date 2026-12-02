package com.cantina.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponseUsuarioDTO(
        Long id,
        List<ItemPedidoDTO> produtos,
        LocalDateTime dataPedido,
        BigDecimal valorTotal
) {
}