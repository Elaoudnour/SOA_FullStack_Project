package ws.rest.soaactivity6backend.dto;

import lombok.Data;

@Data
public class RevenueResponse {
    private String message;

    // Optional: constructor for convenience
    public RevenueResponse(String message) {
        this.message = message;
    }
}
