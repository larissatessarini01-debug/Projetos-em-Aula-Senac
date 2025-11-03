package br.senac.projetoget;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Usuario {

    @GetMapping("usuario/{usuario}")
    public String nomeUsuario (@PathVariable String usuario){
        StringBuilder resultado = new StringBuilder();

        for (int i=0; i<=10; i++){
            resultado.append(usuario).append("\n");
        }
        return resultado.toString();
    }
}
