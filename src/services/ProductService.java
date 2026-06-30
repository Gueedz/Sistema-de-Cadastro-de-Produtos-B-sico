package services;

import entities.Product;
import exceptions.ProductExceptions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ProductService {

    private final List<Product> produtos = new ArrayList<>();

    public void adicionar(Product produto) {

        boolean existe = produtos.stream()
                .anyMatch(p -> p.getId().equals(produto.getId()));

        if (existe) {
            throw new ProductExceptions("Já existe um produto com esse ID.");
        }

        produtos.add(produto);
    }

    public List<Product> listar() {

        return produtos.stream()
                .sorted(Comparator.comparing(Product::getNome))
                .toList();

    }

    public Product buscar(Integer id) {

        Optional<Product> produto = produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();

        return produto.orElseThrow(() ->
                new ProductExceptions("Produto não encontrado."));
    }

    public void remover(Integer id) {

        Product produto = buscar(id);

        produtos.remove(produto);
    }

}