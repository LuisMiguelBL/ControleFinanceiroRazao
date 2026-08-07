package com.br.controleFinanceiro.Razao.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record RegisterResponseDTO(

        UUID id,
        String nome,
        String email,
        LocalDateTime dataCriacao
) {
}
