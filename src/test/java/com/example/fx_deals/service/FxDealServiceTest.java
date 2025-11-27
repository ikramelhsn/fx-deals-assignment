package com.example.fx_deals.service;

import com.example.fx_deals.dto.FxDealRequest;
import com.example.fx_deals.entity.FxDeal;
import com.example.fx_deals.repository.FxDealRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FxDealServiceTest {

    @Mock
    private FxDealRepository repository;

    @InjectMocks
    private FxDealService service;

    private FxDealRequest buildRequest(String id) {
        FxDealRequest req = new FxDealRequest();
        req.setDealUniqueId(id);
        req.setFromCurrencyIsoCode("EUR");
        req.setToCurrencyIsoCode("USD");
        req.setDealTimestamp(LocalDateTime.now());
        req.setDealAmount(BigDecimal.valueOf(1000));
        return req;
    }

    @Test
    void importDeals_ignoreDuplicates() {
        FxDealRequest req1 = buildRequest("FX-200");

        when(repository.existsByDealUniqueId("FX-200")).thenReturn(true);

        var result = service.importDeals(List.of(req1));

        assertEquals(0, result.getSavedCount());
        assertEquals(1, result.getSkippedCount());
        assertFalse(result.getErrors().isEmpty());
        verify(repository, never()).save(any(FxDeal.class));
    }

    @Test
    void importDeals_saveNewDeals() {
        FxDealRequest req1 = buildRequest("FX-201");

        when(repository.existsByDealUniqueId("FX-201")).thenReturn(false);
        when(repository.save(any(FxDeal.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var result = service.importDeals(List.of(req1));

        assertEquals(1, result.getSavedCount());
        assertEquals(0, result.getSkippedCount());
        assertTrue(result.getErrors().isEmpty());
        verify(repository, times(1)).save(any(FxDeal.class));
    }
}
