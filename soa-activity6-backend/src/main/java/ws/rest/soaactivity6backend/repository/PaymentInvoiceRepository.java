package ws.rest.soaactivity6backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ws.rest.soaactivity6backend.entities.PaymentInvoice;

import java.util.List;

public interface PaymentInvoiceRepository extends JpaRepository<PaymentInvoice, Long> {

    @Query(value = """
        SELECT invoice_id, SUM(amount)
        FROM payment_invoice
        GROUP BY invoice_id
    """, nativeQuery = true)
    List<Object[]> getPaidAmounts();
}
