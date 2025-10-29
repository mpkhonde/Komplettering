package komplettering.repository;

import komplettering.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;


// repo för produkten, pratar med databasen
public interface ProductRepository extends JpaRepository<Product, Long> {
    // inget extra behövs, JPA fixar resten
}
