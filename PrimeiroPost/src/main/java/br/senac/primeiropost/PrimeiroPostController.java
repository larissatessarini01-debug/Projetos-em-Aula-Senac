package br.senac.primeiropost;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("postagem")
public class PrimeiroPostController {

    @PostMapping("enviar-mensagem")
    public String criarPostagem(
            @RequestBody Mensagem mensagem
    ) {
        System.out.println(mensagem.toString());
        return "Mensagem " + mensagem.toString() + " enviada com sucesso!";
    }

}
