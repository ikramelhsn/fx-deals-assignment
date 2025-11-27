package com.example.fx_deals.dto;

import java.util.List;

public class FxDealImportResult {

    private int savedCount;
    private int skippedCount;
    private List<String> errors;

    public FxDealImportResult(int savedCount, int skippedCount, List<String> errors) {
        this.savedCount = savedCount;
        this.skippedCount = skippedCount;
        this.errors = errors;
    }

    public int getSavedCount() {
        return savedCount;
    }

    public int getSkippedCount() {
        return skippedCount;
    }

    public List<String> getErrors() {
        return errors;
    }
}
