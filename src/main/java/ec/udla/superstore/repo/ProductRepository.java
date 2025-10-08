package ec.udla.superstore.repo;

import ec.udla.superstore.model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Repository
public class ProductRepository {
    private final List<Product> data = List.of(
            new Product(1L, "Café Rubia Divina", 3.50),
            new Product(2L, "Té Verde", 2.25),
            new Product(3L, "Galletas de Avena", 1.75)
    );

    public Optional<Product> findById(Long id) {
        slowIO();
        return data.stream().filter(p -> p.id().equals(id)).findFirst();
    }

    public List<Product> findAll() {
        slowIO();
        return data;
    }

    private void slowIO() {
        try { TimeUnit.SECONDS.sleep(2); } catch (InterruptedException ignored) {}
    }
}
