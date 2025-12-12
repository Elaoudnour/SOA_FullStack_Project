package ws.rest.soaactivity6backend.dto;
import lombok.Data;

@Data
public class InvoiceDTO {
    private Long id;
    private String invoiceNumber;

    private Double invoiceTotal;
    private Double paidAmount;
    private Double unpaidAmount;

//    public void setId(Long invoiceId) {
//    }
//
//    public void setInvoiceNumber(String invoiceNumber) {
//    }
//
//    public void setInvoiceTotal(Double invoiceTotal) {
//    }
//
//    public void setPaidAmount(double paidAmount) {
//    }
//
//    public void setUnpaidAmount(double unpaidAmount) {
//    }
}
