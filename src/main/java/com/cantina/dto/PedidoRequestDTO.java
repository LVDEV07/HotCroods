package com.cantina.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public record PedidoRequestDTO(
        @NotEmpty(message = "O pedido precisa ter pelo menos um produto")
        List<@Valid ItemPedidoDTO> produtos,

        @NotNull(message = "O usuário é obrigatório")
        Long usuarioId
) {}

