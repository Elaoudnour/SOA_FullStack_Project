package ws.rest.soaactivity6backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ws.rest.soaactivity6backend.dto.*;
import ws.rest.soaactivity6backend.services.ClientStatsService;

import java.util.List;

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ClientStatsController {

    private final ClientStatsService service;

    @GetMapping("/client/{clientId}")
    public ClientStatisticsDTO getClientStats(@PathVariable Long clientId) {
        return service.getClientStatistics(clientId);
    }

    @GetMapping("/loyal-customers")
    public List<LoyalCustomerDTO> getLoyalCustomers() {
        return service.getMostLoyalCustomers();
    }

    // Add this inside your ClientStatsController class
    @GetMapping("/client/{clientId}/revenue")
    public RevenueResponse getClientRevenueOnly(@PathVariable Long clientId) {
        Double revenue = service.getClientRevenue(clientId);
        String message = "Revenue of client " + clientId + " is " + revenue + " DH";
        return new RevenueResponse(message);
    }
}


