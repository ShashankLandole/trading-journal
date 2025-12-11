package com.tradingjournal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.tradingjournal.model.TradingJournalEntity;


public interface TradingJournalService {
	
	List<TradingJournalEntity> getAllEntries();
    // Basic CRUD operations
	TradingJournalEntity createEntry(TradingJournalEntity entry);
    TradingJournalEntity getEntryById(Long id);
    TradingJournalEntity updateEntry(Long id,TradingJournalEntity entry);
    void  deleteEntry(Long id);

}
