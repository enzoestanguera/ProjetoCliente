package br.com.fiap.entities;

//visibilidade, tipos de dados e atributos

public class Endereco {
    private String Logradouro;
    private int numero;
    private String Cep;
    private String estado;
    private String complemento;
    private String bairro;
    private String cidade;

    //Getters and Setters ( Entrada e saida)

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getLogradouro() {
        return Logradouro;
    }

    public void setLogradouro(String logradouro) {
        Logradouro = logradouro;
    }

    public String getCep() {
        return Cep;
    }

    public void setCep(String cep) {
        Cep = cep;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    //toString

    @Override
    public String toString() {
        return "\n\nEndereco{" +
                "\nLogradouro='" + Logradouro + '\'' +
                "\n numero=" + numero +
                "\n Cep='" + Cep + '\'' +
                "\nestado='" + estado + '\'' +
                "\ncomplemento='" + complemento + '\'' +
                "\nbairro='" + bairro + '\'' +
                "\ncidade='" + cidade + '\'';
    }
}
