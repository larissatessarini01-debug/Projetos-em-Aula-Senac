package br.senac.primeirodeletepatch.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("apagar-dados")
public class RequisicoesDeleteController {

    @DeleteMapping("id/{id}")
    public ResponseEntity<Void> apagarDados(@PathVariable("id") Long nossoId) {
        System.out.println("Valor do nosso id: " + nossoId);
        return ResponseEntity.noContent().build();

        String curso = informatica;
        String teste = "informatica";
        System.out.println(curso + teste);
    }

}
