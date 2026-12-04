package com.academia.api.DTOS;

import com.academia.api.Model.Aula;
import com.academia.api.Model.Instrutor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public record InstrutorResponseDTO(Long instrutorId, String nome, String especialidade, List<Long> aulasId) {

    public static InstrutorResponseDTO fromEntity(Instrutor instrutor){
        List<Long> idAulas =
                instrutor.getAulas() != null ? instrutor.getAulas().stream().map(Aula::getId).toList() : Collections.emptyList();
        return new InstrutorResponseDTO(instrutor.getId(), instrutor.getNome(), instrutor.getEspecialidade(), idAulas);
    }
}
