package entities;

public class Product {

    private Integer id;
    private String nome;
    private Double preco;

    public Product() {
    }

    public Product (Integer id, String nome, Double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return String.format("""
                ------------------------
                ID: %d
                Nome: %s
                Preço: R$ %.2f
                """, id, nome, preco);
    }
}
