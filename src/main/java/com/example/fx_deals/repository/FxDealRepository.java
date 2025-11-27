package com.example.fx_deals.repository;

import com.example.fx_deals.entity.FxDeal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FxDealRepository extends JpaRepository<FxDeal, Long> {
    boolean existsByDealUniqueId(String dealUniqueId);
}
