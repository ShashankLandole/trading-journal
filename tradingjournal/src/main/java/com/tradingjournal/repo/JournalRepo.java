package com.tradingjournal.repo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tradingjournal.model.TradingJournalEntity;

public interface JournalRepo extends JpaRepository<TradingJournalEntity, Long> {
	
//	List<TradingJournalEntity> findByAssetType(String assetType);
//    List<TradingJournalEntity> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
//    List<TradingJournalEntity> findByStrategy(String strategy);
//	

}
