package com.cantina.dto;

import java.time.LocalDateTime;
import java.util.List;

public record PedidoRequestDTO(

        List<ItemPedidoDTO> produtos,
        Long usuarioId

) {
}
