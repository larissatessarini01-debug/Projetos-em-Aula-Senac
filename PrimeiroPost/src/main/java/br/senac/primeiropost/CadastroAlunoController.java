package br.senac.primeiropost;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("cadastro-aluno")
public class CadastroAlunoController {

    @PostMapping("cadastrar")
    public AlunoResponse cadastrarAluno(
            @RequestBody AlunoRequest al) {

        if(al.getIdade() < 18) {
            return new AlunoResponse(
                    al.getNome(), false);
        } else return new AlunoResponse(
                al.getNome(), true);
    }
}
