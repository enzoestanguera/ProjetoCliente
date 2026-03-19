package br.com.fiap.entities;

//visibilidade, tipos de dados e atributos

public class Produto {
    private String marca;
    private String tipo;
    private double preco;
    private int codigo;

    //Getters and Setters ( Entrada e saida)

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
     //toString
    @Override
    public String toString() {
        return "\n\nProduto{" +
                "\nmarca='" + marca + '\'' +
                "\n tipo='" + tipo + '\'' +
                "\n preco=" + preco +
                "\n codigo=" + codigo;
    }
}
