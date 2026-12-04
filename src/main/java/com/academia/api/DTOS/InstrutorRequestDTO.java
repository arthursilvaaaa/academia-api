package com.academia.api.DTOS;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record InstrutorRequestDTO(@NotBlank String nome,
                                  @NotBlank String especialidade,
                                  @NotNull List<Long> aulasId
                                  ) {
}
