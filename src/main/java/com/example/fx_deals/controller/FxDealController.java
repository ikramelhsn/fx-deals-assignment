package com.example.fx_deals.controller;

import com.example.fx_deals.dto.FxDealImportResult;
import com.example.fx_deals.dto.FxDealRequest;
import com.example.fx_deals.entity.FxDeal;
import com.example.fx_deals.service.FxDealService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/deals")
public class FxDealController {

    private final FxDealService service;

    public FxDealController(FxDealService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<FxDeal> create(@Valid @RequestBody FxDealRequest request) {
        return new ResponseEntity<>(service.saveDeal(request), HttpStatus.CREATED);
    }
    @PostMapping("/import")
    public ResponseEntity<FxDealImportResult> importDeals(
            @Valid @RequestBody List<FxDealRequest> requests) {

        FxDealImportResult result = service.importDeals(requests);
        return ResponseEntity.ok(result);
    }
}
