package ws.rest.soaactivity6backend.metier;
import ws.rest.soaactivity6backend.dto.ClientStatisticsDTO;
import ws.rest.soaactivity6backend.dto.LoyalCustomerDTO;

import java.util.List;

public interface ClientStatsMetier {

    ClientStatisticsDTO computeClientStatistics(Long clientId);

    List<LoyalCustomerDTO> getMostLoyalCustomers();

    Double getClientRevenue(Long clientId);
}
