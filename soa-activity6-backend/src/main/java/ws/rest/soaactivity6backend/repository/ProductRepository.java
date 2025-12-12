package ws.rest.soaactivity6backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ws.rest.soaactivity6backend.entities.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Top purchased products for a client
    @Query(value = """
        SELECT p.name, SUM(il.quantity)
        FROM invoice i
        JOIN invoice_line il ON i.id = il.invoice_id
        JOIN product p ON il.product_id = p.id
        WHERE i.client_id = :clientId
        GROUP BY p.id
        ORDER BY SUM(il.quantity) DESC
        LIMIT 5
    """, nativeQuery = true)
    List<Object[]> getTopProducts(Long clientId);
}
