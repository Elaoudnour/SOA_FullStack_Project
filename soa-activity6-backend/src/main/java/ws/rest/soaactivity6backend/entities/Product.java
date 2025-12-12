package ws.rest.soaactivity6backend.entities;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "product")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private String name;

    @Column(name = "unit_price")
    private Double unitPrice;

    @Column(name = "stock_quantity")
    private Integer stockQuantity;

    @Column(name = "purchase_date")
    private LocalDate purchaseDate;

    private Double weight;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}

