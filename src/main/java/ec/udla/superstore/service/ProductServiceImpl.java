package ec.udla.superstore.service;

import ec.udla.superstore.model.Product;
import ec.udla.superstore.repo.ProductRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    @Cacheable("products")
    public List<Product> all() {
        return repo.findAll();
    }

    @Override
    @Cacheable(value = "products", key = "#id")
    public Product byId(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("No existe producto " + id));
    }
}
