package komplettering.controller;

import komplettering.entity.Product;
import komplettering.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

// controller för produkter
@RestController
@RequestMapping("/products") // bas-url
public class ProductController {

    private final ProductRepository repo; // koppling till db

    // konstruktor
    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    // hämta produkt via id
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        Optional<Product> found = repo.findById(id); // kollar om produkten finns

        if (found.isPresent()) {
            return ResponseEntity.ok(found.get()); // om hittad, returnera den
        } else {
            return ResponseEntity.notFound().build(); // annars 404
        }
    }

    // skapa ny produkt
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product p) {
        Product saved = repo.save(p); // sparar produkten
        return ResponseEntity.created(URI.create("/products/" + saved.getId())).body(saved);
    }
}
