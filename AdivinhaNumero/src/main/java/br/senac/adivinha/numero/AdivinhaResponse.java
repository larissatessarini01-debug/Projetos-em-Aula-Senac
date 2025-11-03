package br.senac.adivinha.numero;

public class AdivinhaResponse {

    private Integer numeroAleatorio;
    String resultado;

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public Integer getNumeroAleatorio() {
        return numeroAleatorio;
    }

    public void setNumeroAleatorio(Integer numeroAleatorio) {
        this.numeroAleatorio = numeroAleatorio;
    }

    public AdivinhaResponse(Integer numeroAleatorio) {
        this.numeroAleatorio = numeroAleatorio;
    }

    public AdivinhaResponse(String resultado) {
        this.resultado = resultado;
    }
}
