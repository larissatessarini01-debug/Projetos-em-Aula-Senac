package br.senac.projetoget;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Lista {
    @GetMapping("/lista")
    public List <Integer> getNumeros(){
        List<Integer> lista = new ArrayList<>();
        for (int i=1; i<=15; i++){
            lista.add(i);
        }
        return lista;
    }

}
