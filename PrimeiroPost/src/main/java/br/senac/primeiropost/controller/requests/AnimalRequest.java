package br.senac.primeiropost.controller.requests;

import jakarta.validation.constraints.*;

public class AnimalRequest {

    @NotBlank(message = "nome é obrigatório")
    @Size(min = 10, max = 20, message = "nome pode ter no minimo 10 e máximo 20 caracteres")
    private String nome;
    @NotBlank(message = "Raca é obrigatória")
    @Size(max = 20, message = "Raca pode ter no máximo 20 caracteres")
    private String raca;
    @NotNull(message = "ano é obrigatório")
    @Min(value = 2015, message = "ano mínimo é 2015")
    @Max(value = 2025, message = "ano maximo é 2025")
    private Integer anoNascimento;
    @NotBlank(message = "cor é obrigatória")
    @Size(max = 20, message = "cor pode ter no máximo 20 caracteres")
    private String cor;
    @NotNull(message = "peso é obrigatório")
    @Min(value = 10, message = "peso mínimo é 10")
    @Max(value = 80, message = "peso maximo é 80")
    private Double peso;
    @NotBlank(message = "nome do dono é obrigatório")
    @Size(max = 20, message = "nome do dono pode ter no máximo 20 caracteres")
    private String nomeDono;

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

    @Override
    public String toString() {
        return "AnimalRequest{" +
                "nome='" + nome + '\'' +
                ", raca='" + raca + '\'' +
                ", anoNascimento=" + anoNascimento +
                ", cor='" + cor + '\'' +
                ", peso=" + peso +
                ", nomeDono='" + nomeDono + '\'' +
                '}';
    }
}
