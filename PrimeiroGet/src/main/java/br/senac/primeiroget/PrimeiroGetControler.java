package br.senac.primeiroget;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("somar")
public class PrimeiroGetControler {

    @RequestMapping("primeiro-num/{n1}/segundo-num/{n2}")
    public Integer somarDoisNumeros(
            @PathVariable("n1") Integer numero1,
            @PathVariable("n2") Integer numero2){
        return numero1+numero2;
    }
}
