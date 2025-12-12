package ws.rest.soaactivity6backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ws.rest.soaactivity6backend.entities.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    @Query(value = """
        SELECT c.id,
               CONCAT(c.first_name, ' ', c.last_name) AS full_name,
               SUM(il.quantity * il.unit_price) AS total_revenue
        FROM client c
        JOIN invoice i ON c.id = i.client_id
        JOIN invoice_line il ON i.id = il.invoice_id
        GROUP BY c.id
        ORDER BY total_revenue DESC
    """, nativeQuery = true)
    List<Object[]> getLoyalCustomers();
}
