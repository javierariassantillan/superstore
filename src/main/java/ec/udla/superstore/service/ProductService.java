package ec.udla.superstore.service;

import ec.udla.superstore.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> all();
    Product byId(Long id);
}
