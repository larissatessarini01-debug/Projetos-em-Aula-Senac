package br.senac.primeiropost.controller;

import br.senac.primeiropost.controller.requests.AnimalRequest;
import br.senac.primeiropost.controller.responses.AnimalResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("patch")
public class PatchController {

    @PatchMapping("animal/id/{id}")
    public ResponseEntity<AnimalResponse> patchAnimal(@PathVariable Integer id,
                                                      @RequestBody AnimalRequest request) {
        System.out.println("Patch animal com id: " + id);
        System.out.println("Animal Request: " + request);
        return ResponseEntity.ok()
                .body(
                        new AnimalResponse(
                        id,
                        request.getNome(),
                        request.getRaca(),
                        request.getAnoNascimento(),
                        request.getCor(),
                        request.getPeso(),
                        request.getNomeDono())
                );
    }

}
