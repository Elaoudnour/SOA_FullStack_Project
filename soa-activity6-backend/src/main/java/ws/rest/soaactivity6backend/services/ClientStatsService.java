package ws.rest.soaactivity6backend.services;
import ws.rest.soaactivity6backend.dto.*;

import java.util.List;

public interface ClientStatsService {

    ClientStatisticsDTO getClientStatistics(Long clientId);

    List<LoyalCustomerDTO> getMostLoyalCustomers();

    // File: ClientStatsService.java
    Double getClientRevenue(Long clientId);
}
