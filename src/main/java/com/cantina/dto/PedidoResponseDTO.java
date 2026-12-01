package com.cantina.dto;

import com.cantina.model.Produto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponseDTO(
        Long id,
        List<ItemPedidoDTO> produtos,
        Long usuarioID,
        LocalDateTime dataPedido,
        BigDecimal valorTotal
) {
}
