package br.senac.primeirodeletepatch.controller;

import br.senac.primeirodeletepatch.controller.requests.PessoaRequest;
import br.senac.primeirodeletepatch.controller.responses.PessoaResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("atualizar")
public class RequisicoesPatchController {

    @PatchMapping("id/{id}")
    public ResponseEntity<PessoaResponse> atualizarDados(@PathVariable("id") Long nossoId,
                                         @RequestBody PessoaRequest request) {
        System.out.println("ID: " + nossoId);
        System.out.println("Objeto: " + request);
        PessoaResponse response = this.criarResponse(nossoId, request);
        return ResponseEntity.ok(response);

    }

    private PessoaResponse criarResponse(Long id, PessoaRequest r){
        return new PessoaResponse(
                id,
                r.getNome(),
                r.getIdade(),
                r.getNacionalidade(),
                r.getCpf(),
                r.getEstadoCivil(),
                r.getSexo(),
                r.getAltura()
        );
    }
}
