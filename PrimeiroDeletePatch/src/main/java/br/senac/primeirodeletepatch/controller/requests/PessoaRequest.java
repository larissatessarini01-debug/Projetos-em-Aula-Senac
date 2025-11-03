package br.senac.primeirodeletepatch.controller.requests;

import jakarta.validation.constraints.*;

public class PessoaRequest {

    @NotBlank(message = "nome é obrigatório")
    @Size(max = 20, message = "nome pode ter no máximo 20 caracteres")
    private String nome;
    @NotNull(message = "idade é obrigatória")
    @Min(value = 10, message = "idade mínima é 10")
    @Max(value = 80, message = "idade mínima é 80")
    private Integer idade;
    @NotBlank(message = "nacionalidade é obrigatória")
    @Size(max = 20, message = "nome pode ter no máximo 20 caracteres")
    private String nacionalidade;
    @NotBlank(message = "cpf é obrigatório")
    @Min(value = 11, message = "quantidade mínima de caracteres é 11")
    @Size(max = 11, message = "quantidade maxima de caracteres é 11")
    private String cpf;
    @NotNull(message = "estado civil é obrigatório")
    @Min(value = 0, message = "valor minimo é = 0")
    @Max(value = 2, message = "valor maximo é = 2")
    private Integer estadoCivil; // 0 Solteiro, 1 Casado, 2 Metade da Laranja
    @NotNull(message = "sexo é obrigatório")
    @Min(value = 0, message = "valor mínimo é 0")
    @Max(value = 2, message = "idade máximo é 2")
    private Integer sexo; // 0 Feminino, 1 Masculino, 2 Outros
    @NotNull(message = "altura é obrigatória")
    private Double altura;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Integer getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(Integer estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public Integer getSexo() {
        return sexo;
    }

    public void setSexo(Integer sexo) {
        this.sexo = sexo;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    @Override
    public String toString() {
        return "PessoaRequest{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", nacionalidade='" + nacionalidade + '\'' +
                ", cpf='" + cpf + '\'' +
                ", estadoCivil=" + estadoCivil +
                ", sexo=" + sexo +
                ", altura=" + altura +
                '}';
    }
}