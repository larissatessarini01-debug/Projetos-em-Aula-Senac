package br.senac.projetoget;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProjetoGetController {

    @GetMapping("/nome/{nome}")
    public String gostaDeEstudar (@PathVariable String nome){
        return nome + " gosta de estudar";
    }
 }

