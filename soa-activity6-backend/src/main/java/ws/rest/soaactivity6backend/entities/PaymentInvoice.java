package ws.rest.soaactivity6backend.entities;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class PaymentInvoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Invoice invoice;

    @ManyToOne
    private Payment payment;

    private Double amount;
}

