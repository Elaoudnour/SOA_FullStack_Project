package ws.rest.soaactivity6backend.metier.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ws.rest.soaactivity6backend.dto.*;
import ws.rest.soaactivity6backend.metier.ClientStatsMetier;
import ws.rest.soaactivity6backend.repository.*;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ClientStatsMetierImpl implements ClientStatsMetier {

    // ADD "final" → THIS IS CRITICAL!
    private final InvoiceRepository invoiceRepo;
    private final PaymentInvoiceRepository paymentRepo;
    private final ProductRepository productRepo;
    private final ClientRepository clientRepo;

    @Override
    public ClientStatisticsDTO computeClientStatistics(Long clientId) {
        ClientStatisticsDTO stats = new ClientStatisticsDTO();

        // 1. Total Revenue
        Double totalRevenue = invoiceRepo.getTotalRevenue(clientId);
        stats.setTotalRevenue(totalRevenue != null ? totalRevenue : 0.0);

        // 2. All invoices with totals
        List<Object[]> invoiceRows = invoiceRepo.getInvoiceTotals(clientId);

        // 3. Map of invoice_id → total paid
        Map<Long, Double> paidMap = new HashMap<>();
        for (Object[] row : paymentRepo.getPaidAmounts()) {
            Long invId = ((Number) row[0]).longValue();
            Double amount = row[1] != null ? ((Number) row[1]).doubleValue() : 0.0;
            paidMap.put(invId, amount);
        }

        List<InvoiceDTO> paidInvoices = new ArrayList<>();
        List<InvoiceDTO> unpaidInvoices = new ArrayList<>();
        double outstanding = 0.0;

        // 4. Build paid/unpaid lists
        for (Object[] row : invoiceRows) {
            Long id = ((Number) row[0]).longValue();
            String number = (String) row[1];
            Double total = row[2] != null ? ((Number) row[2]).doubleValue() : 0.0;

            double paid = paidMap.getOrDefault(id, 0.0);
            double unpaid = total - paid;

            InvoiceDTO dto = new InvoiceDTO();
            dto.setId(id);
            dto.setInvoiceNumber(number);
            dto.setInvoiceTotal(total);
            dto.setPaidAmount(paid);
            dto.setUnpaidAmount(unpaid);

            if (unpaid > 0.01) {
                unpaidInvoices.add(dto);
                outstanding += unpaid;
            } else {
                paidInvoices.add(dto);
            }
        }

        stats.setPaidInvoices(paidInvoices);
        stats.setUnpaidInvoices(unpaidInvoices);
        stats.setOutstandingPayments(outstanding);

        // 5. Top 5 products
        List<ProductStatDTO> topProducts = new ArrayList<>();
        for (Object[] row : productRepo.getTopProducts(clientId)) {
            ProductStatDTO p = new ProductStatDTO();
            p.setProductName((String) row[0]);
            p.setTotalBought(((Number) row[1]).longValue());
            topProducts.add(p);
        }
        stats.setTopProducts(topProducts);

        return stats;
    }

    @Override
    public List<LoyalCustomerDTO> getMostLoyalCustomers() {
        List<LoyalCustomerDTO> result = new ArrayList<>();
        for (Object[] row : clientRepo.getLoyalCustomers()) {
            LoyalCustomerDTO dto = new LoyalCustomerDTO();
            dto.setClientId(((Number) row[0]).longValue());
            dto.setFullName((String) row[1]);
            dto.setTotalRevenue(row[2] != null ? ((Number) row[2]).doubleValue() : 0.0);
            result.add(dto);
        }
        return result;
    }

    @Override
    public Double getClientRevenue(Long clientId) {
        Double revenue = invoiceRepo.getTotalRevenue(clientId);
        return revenue != null ? revenue : 0.0;
    }
}