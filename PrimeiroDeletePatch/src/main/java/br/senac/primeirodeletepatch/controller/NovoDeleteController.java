package br.senac.primeirodeletepatch.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("delete")
public class NovoDeleteController {

    @DeleteMapping("id/{id}")
    public ResponseEntity<Void> delete (@PathVariable("id") Long animal) {
        System.out.println("Valor do id: " + animal);
        return ResponseEntity.noContent().build();
    }

}
