package com.example.fx_deals.service;

import com.example.fx_deals.dto.FxDealImportResult;
import com.example.fx_deals.dto.FxDealRequest;
import com.example.fx_deals.entity.FxDeal;
import com.example.fx_deals.repository.FxDealRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class FxDealService {

    private static final Logger LOGGER = LoggerFactory.getLogger(FxDealService.class);

    private final FxDealRepository repository;

    public FxDealService(FxDealRepository repository) {
        this.repository = repository;
    }

    /**
     * Save a single deal.
     * Throws error if the deal already exists.
     */
    @Transactional
    public FxDeal saveDeal(FxDealRequest req) {

        if (repository.existsByDealUniqueId(req.getDealUniqueId())) {
            throw new IllegalArgumentException("Deal already exists");
        }

        FxDeal deal = mapToEntity(req);
        LOGGER.info("Deal {} saved successfully", req.getDealUniqueId());

        return repository.save(deal);
    }

    /**
     * Import a list of deals.
     * Does NOT rollback the whole transaction if one deal fails.
     */
    @Transactional(noRollbackFor = Exception.class)
    public FxDealImportResult importDeals(List<FxDealRequest> requests) {

        int saved = 0;
        int skipped = 0;
        List<String> errors = new ArrayList<>();

        LOGGER.info("Starting import of {} deals", requests.size());

        for (FxDealRequest req : requests) {
            try {

                if (repository.existsByDealUniqueId(req.getDealUniqueId())) {
                    skipped++;
                    String msg = "Deal " + req.getDealUniqueId() + " already exists";
                    LOGGER.warn(msg);
                    errors.add(msg);
                    continue;
                }

                FxDeal deal = mapToEntity(req);
                repository.save(deal);
                saved++;

                LOGGER.info("Deal {} imported successfully", req.getDealUniqueId());

            } catch (Exception ex) {
                String msg = "Error for deal " + req.getDealUniqueId() + " : " + ex.getMessage();
                LOGGER.error(msg, ex);
                errors.add(msg);
            }
        }

        LOGGER.info("Import finished - saved: {}, skipped: {}", saved, skipped);
        return new FxDealImportResult(saved, skipped, errors);
    }

    /**
     * Common mapping method from DTO to Entity
     */
    private FxDeal mapToEntity(FxDealRequest req) {
        FxDeal deal = new FxDeal();
        deal.setDealUniqueId(req.getDealUniqueId());
        deal.setFromCurrency(req.getFromCurrencyIsoCode());
        deal.setToCurrency(req.getToCurrencyIsoCode());
        deal.setDealTimestamp(req.getDealTimestamp());
        deal.setDealAmount(req.getDealAmount());
        return deal;
    }
}
