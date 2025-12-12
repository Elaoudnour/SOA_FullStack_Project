package ws.rest.soaactivity6backend.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ws.rest.soaactivity6backend.dto.*;
import ws.rest.soaactivity6backend.metier.ClientStatsMetier;
import ws.rest.soaactivity6backend.services.ClientStatsService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientStatsServiceImpl implements ClientStatsService {

    private final ClientStatsMetier metier;

    @Override
    public ClientStatisticsDTO getClientStatistics(Long clientId) {
        return metier.computeClientStatistics(clientId);
    }

    @Override
    public List<LoyalCustomerDTO> getMostLoyalCustomers() {
        return metier.getMostLoyalCustomers();
    }

    @Override
    public Double getClientRevenue(Long clientId) {
        return metier.getClientRevenue(clientId);
    }
}

