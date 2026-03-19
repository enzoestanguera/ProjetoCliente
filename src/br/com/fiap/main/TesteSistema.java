package br.com.fiap.main;

import br.com.fiap.entities.Cliente;
import br.com.fiap.entities.Endereco;
import br.com.fiap.entities.Produto;

public class TesteSistema {
    public static void main(String[] args) {

        Cliente objCliente = new Cliente();
        Endereco objEndereco = new Endereco();
        Produto objProduto = new Produto();

        objCliente.setName("");
        objCliente.setIdade(90);
        objCliente.setCpf("");
        objCliente.setAltura(1.90);


        objEndereco.setEstado("");
        objEndereco.setComplemento("");
        objEndereco.setNumero(90);
        objEndereco.setCidade("");
        objEndereco.setBairro("");
        objEndereco.setLogradouro("");
        objEndereco.setCep("");
        objCliente.setEndereco(objEndereco);


        objProduto.setTipo("");
        objProduto.setPreco(1.90);
        objProduto.setMarca("");
        objProduto.setCodigo(8090);

        System.out.println(
                objCliente + "" + objProduto
        );

    }
}
