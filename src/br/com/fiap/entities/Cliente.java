package br.com.fiap.entities;

//visibilidade, tipos de dados e atributos

public class Cliente {
    private String name;
    private int idade;
    private String Cpf;
    private double altura;
    private Endereco endereco;


    //Getters and Setters ( Entrada e saida)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return Cpf;
    }

    public void setCpf(String cpf) {
        Cpf = cpf;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }


    //toString


    @Override
    public String toString() {
        return "Cliente{" +
                "\nname='" + name + '\'' +
                "\n idade=" + idade +
                "\n Cpf='" + Cpf + '\'' +
                "\n altura=" + altura + endereco;
    }
}
