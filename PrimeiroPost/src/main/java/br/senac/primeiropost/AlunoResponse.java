package br.senac.primeiropost;

public class AlunoResponse {

    private String nome;
    private Boolean maiorIdade;

    public AlunoResponse(String nome, Boolean maiorIdade) {
        this.nome = nome;
        this.maiorIdade = maiorIdade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Boolean getMaiorIdade() {
        return maiorIdade;
    }

    public void setMaiorIdade(Boolean maiorIdade) {
        this.maiorIdade = maiorIdade;
    }

    @Override
    public String toString() {
        return "AlunoResponse{" +
                "nome='" + nome + '\'' +
                ", maiorIdade=" + maiorIdade +
                '}';
    }
}
