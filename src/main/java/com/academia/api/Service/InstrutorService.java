package com.academia.api.Service;

import com.academia.api.DTOS.InstrutorRequestDTO;
import com.academia.api.DTOS.InstrutorResponseDTO;
import com.academia.api.Model.Aula;
import com.academia.api.Model.Instrutor;
import com.academia.api.Repository.AulaRepository;
import com.academia.api.Repository.InstrutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstrutorService {
    private final InstrutorRepository instrutorRepository;
    private final AulaRepository aulaRepository;

    @Transactional(readOnly = true)
    public InstrutorResponseDTO findById(Long id){
        return InstrutorResponseDTO.fromEntity(instrutorRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Instrutor não encontrado")));
    }

    @Transactional(readOnly = true)
    public List<InstrutorResponseDTO> listAll(){
        return instrutorRepository.findAll()
                .stream().map(InstrutorResponseDTO::fromEntity).toList();
    }

    @Transactional
    public InstrutorResponseDTO save(InstrutorRequestDTO dto){
        Instrutor instrutor = new Instrutor();
        instrutor.setNome(dto.nome());
        instrutor.setEspecialidade(dto.especialidade());
        List<Aula> aulas = aulaRepository.findAllById(dto.aulasId());
        instrutor.setAulas(aulas);
        instrutorRepository.save(instrutor);

        return InstrutorResponseDTO.fromEntity(instrutor);
    }

    @Transactional
    public InstrutorResponseDTO update (Long id, InstrutorRequestDTO dto){
        Instrutor instrutor = instrutorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Instrutor não encontrado"));

        instrutor.setNome(dto.nome());
        instrutor.setEspecialidade(dto.especialidade());
        List<Aula> aulas = aulaRepository.findAllById(dto.aulasId());
        instrutor.setAulas(aulas);

        instrutorRepository.save(instrutor);
        return InstrutorResponseDTO.fromEntity(instrutor);
    }

    @Transactional
    public void deleteById(Long id){
        if (instrutorRepository.existsById(id)) {
            instrutorRepository.deleteById(id);
        }else
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"O instrutor com esse ID não existe");
    }
}
