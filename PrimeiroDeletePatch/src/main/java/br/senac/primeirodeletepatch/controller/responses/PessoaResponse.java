package br.senac.primeirodeletepatch.controller.responses;

public class PessoaResponse {

    private Long id;
    private String nome;
    private Integer idade;
    private String nacionalidade;
    private String cpf;
    private Integer estadoCivil; // 0 Solteiro, 1 Casado, 2 Metade da Laranja
    private Integer sexo; // 0 Feminino, 1 Masculino, 2 Outros
    private Double altura;

    public PessoaResponse(Long id, String nome, Integer idade, String nacionalidade, String cpf, Integer estadoCivil, Integer sexo, Double altura) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.nacionalidade = nacionalidade;
        this.cpf = cpf;
        this.estadoCivil = estadoCivil;
        this.sexo = sexo;
        this.altura = altura;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
}
