// InvoiceRepository.java
package ws.rest.soaactivity6backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ws.rest.soaactivity6backend.entities.Invoice;

import java.util.List;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    @Query(value = """
    SELECT COALESCE(SUM(il.quantity * il.unit_price), 0)
    FROM invoice i
    LEFT JOIN invoice_line il ON i.id = il.invoice_id
    WHERE i.client_id = :clientId
    """, nativeQuery = true)
    Double getTotalRevenue(Long clientId);

    @Query(value = """
    SELECT i.id, i.invoice_number, COALESCE(SUM(il.quantity * il.unit_price), 0)
    FROM invoice i
    LEFT JOIN invoice_line il ON i.id = il.invoice_id
    WHERE i.client_id = :clientId
    GROUP BY i.id, i.invoice_number
    """, nativeQuery = true)
    List<Object[]> getInvoiceTotals(Long clientId);
}