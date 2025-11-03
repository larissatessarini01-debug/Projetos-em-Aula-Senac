package br.senac.delete;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("apagarDados")
public class DeleteController {

    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> deletar (@PathVariable String id){

       System.out.println(id);
       return ResponseEntity.noContent().build();

    }

}



