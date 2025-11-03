package br.senac.primeiropost.controller.responses;

public class AnimalResponse {

    private Integer id;
    private String nome;
    private String raca;
    private Integer anoNascimento;
    private String cor;
    private Double peso;
    private String nomeDono;

    public AnimalResponse(Integer id, String nome, String raca, Integer ano1Nascimento, String cor, Double peso, String nomeDono) {
        this.id = id;
        this.nome = nome;
        this.raca = raca;
        this.anoNascimento = ano1Nascimento;
        this.cor = cor;
        this.peso = peso;
        this.nomeDono = nomeDono;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public Integer getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(Integer anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getNomeDono() {
        return nomeDono;
    }

    public void setNomeDono(String nomeDono) {
        this.nomeDono = nomeDono;
    }
}
