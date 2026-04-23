/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cadastroprodutos;

/**
 *
 * @author Angela
 */
public class Produtos {
    private int id;
    private String nome;
    private String categoria;
    private int quantidade;
    private double preco;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
    
    
    
    
    public void imprimirprod () {
        
        System.out.println("--------------------------------------------------------------------");
        System.out.println("-- nome -- categoria -- preço -- quantidade disponível -- :");
        System.out.println("[ "+nome+" ] [ "+categoria+" ] [R$ "+preco+" ]"+quantidade+"[] ");
        System.out.println("--------------------------------------------------------------------");
        
        
    }
   
    
}
