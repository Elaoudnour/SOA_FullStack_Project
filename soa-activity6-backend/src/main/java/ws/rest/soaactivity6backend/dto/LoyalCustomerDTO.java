package ws.rest.soaactivity6backend.dto;

import lombok.Data;

@Data
public class LoyalCustomerDTO {
    private Long clientId;
    private String fullName;
    private Double totalRevenue;

//    public void setTotalRevenue(double v) {
//    }
//
//    public void setClientId(long l) {
//    }
//
//    public void setFullName(String s) {
//    }
}
