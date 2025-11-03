package br.senac.adivinha.numero;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Random;

@RestController
@RequestMapping("adivinha")
public class AdivinhaNumeroController {

    @PostMapping("/numero")
    public ResponseEntity <AdivinhaResponse> adivinharNumero (@RequestBody AdivinhaRequest request){

        int numeroAleatorio = new Random().nextInt(5)+1;

        boolean acertou = request.getNumero() == numeroAleatorio;

        AdivinhaResponse response = new AdivinhaResponse(numeroAleatorio);

        if (acertou) {
            String resultado = "Acertou";
        } else {
            String resultado = "Errrrou";
        }

        if (acertou){
            return ResponseEntity.ok(response);
        } else{
            return ResponseEntity.badRequest().body(response);
        }
    }
}
