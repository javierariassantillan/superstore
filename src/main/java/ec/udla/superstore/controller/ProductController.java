package ec.udla.superstore.controller;

import ec.udla.superstore.model.Product;
import ec.udla.superstore.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) { this.service = service; }

    @GetMapping
    public List<Product> all() { return service.all(); }

    @GetMapping("/{id}")
    public Product byId(@PathVariable Long id) { return service.byId(id); }
}
