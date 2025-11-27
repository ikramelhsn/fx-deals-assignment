package com.example.fx_deals.repository;

import com.example.fx_deals.entity.FxDeal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class FxDealRepositoryTest {

    @Autowired
    private FxDealRepository repository;

    @Test
    void shouldSaveAndFindDeal() {
        // Use a unique ID every time (timestamp)
        String uniqueId = "FX-INT-" + System.currentTimeMillis();

        FxDeal deal = new FxDeal();
        deal.setDealUniqueId(uniqueId);
        deal.setFromCurrency("EUR");
        deal.setToCurrency("USD");
        deal.setDealTimestamp(LocalDateTime.now());
        deal.setDealAmount(BigDecimal.valueOf(500));

        repository.save(deal);

        boolean exists = repository.existsByDealUniqueId(uniqueId);
        assertTrue(exists);
    }
}
