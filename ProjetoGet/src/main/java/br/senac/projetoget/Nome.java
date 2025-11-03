package br.senac.projetoget;

public class Nome {

    private String nome = "Larissa";
    private Integer numero;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Nome(String nome, Integer numero) {
        this.nome = nome;
        this.numero = numero;
    }
}
