package ws.rest.soaactivity6backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class ClientStatisticsDTO {

    private Double totalRevenue;
    private Double outstandingPayments;

    private List<InvoiceDTO> paidInvoices;
    private List<InvoiceDTO> unpaidInvoices;

    private List<ProductStatDTO> topProducts;

//    public void setTotalRevenue(double v) {
//
//    }
//
//    public void setPaidInvoices(List<InvoiceDTO> paidInvoices) {
//    }
//
//    public void setUnpaidInvoices(List<InvoiceDTO> unpaidInvoices) {
//    }
//
//    public void setOutstandingPayments(double totalOutstanding) {
//    }
//
//    public void setTopProducts(List<ProductStatDTO> topProducts) {
//    }

    // DO NOT write any getter/setter manually!
    // Lombok @Data already creates them all correctly
}