package com.academia.api.Controller;

import com.academia.api.DTOS.InstrutorResponseDTO;
import com.academia.api.Model.Instrutor;
import com.academia.api.Service.InstrutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instrutores")
@RequiredArgsConstructor
public class InstrutorController {
    private final InstrutorService instrutorService;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public InstrutorResponseDTO findById(@PathVariable Long id){
        return instrutorService.findById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<InstrutorResponseDTO> listAll(){
        return instrutorService.listAll();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id){
        instrutorService.deleteById(id);
    }
}
