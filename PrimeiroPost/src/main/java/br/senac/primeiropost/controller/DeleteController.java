package br.senac.primeiropost.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("delete")
public class DeleteController {

    @DeleteMapping("animal/id/{id}")
    public ResponseEntity<Void> deleteAnimalById(@PathVariable Integer id) {
        System.out.println("Deletando animal com id: " + id);
        return ResponseEntity.noContent().build() ;
    }
}
