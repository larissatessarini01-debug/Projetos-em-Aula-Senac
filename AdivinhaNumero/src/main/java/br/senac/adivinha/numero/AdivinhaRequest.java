package br.senac.adivinha.numero;

public class AdivinhaRequest {

    private Integer numero;

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public AdivinhaRequest(Integer numero) {
        this.numero = numero;
    }
}
