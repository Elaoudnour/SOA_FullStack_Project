package ws.rest.soaactivity6backend.entities;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "invoice_line")
@Data
public class InvoiceLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private Integer quantity;

    @Column(name = "unit_price")
    private Double unitPrice;
}

