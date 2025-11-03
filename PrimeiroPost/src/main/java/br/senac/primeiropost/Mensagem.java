package br.senac.primeiropost;

public class Mensagem {

    private String autorMensagem;
    private String destinoMensagem;
    private String textoMensagem;

    public String getAutorMensagem() {
        return autorMensagem;
    }

    public void setAutorMensagem(String autorMensagem) {
        this.autorMensagem = autorMensagem;
    }

    public String getDestinoMensagem() {
        return destinoMensagem;
    }

    public void setDestinoMensagem(String destinoMensagem) {
        this.destinoMensagem = destinoMensagem;
    }

    public String getTextoMensagem() {
        return textoMensagem;
    }

    public void setTextoMensagem(String textoMensagem) {
        this.textoMensagem = textoMensagem;
    }

    @Override
    public String toString() {
        return "Mensagem{" +
                "autorMensagem='" + autorMensagem + '\'' +
                ", destinoMensagem='" + destinoMensagem + '\'' +
                ", textoMensagem='" + textoMensagem + '\'' +
                '}';
    }
}
