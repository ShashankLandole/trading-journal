package com.tradingjournal.service.impl;

import java.util.List;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tradingjournal.exception.NullObjectException;
import com.tradingjournal.exception.ResourceNotFoundException;
import com.tradingjournal.model.TradingJournalEntity;
import com.tradingjournal.repo.JournalRepo;
import com.tradingjournal.service.TradingJournalService;

@Service
public class TradingJournalServiceImpl implements TradingJournalService {
	
	
	private static final Logger logger = LoggerFactory.getLogger(TradingJournalServiceImpl.class);
	
	@Autowired
	private JournalRepo journalRepo; 

//	@Override
//	public List<TradingJournalEntity> getAllEntries() {
//		// TODO Auto-generated method stub
//		List<TradingJournalEntity> allUser = journalRepo.findAll();
//		if(allUser.isEmpty()) {
//			throw new NullObjectException("List is Empty"); 
//		}
//		return allUser;
//	}
	
	@Override
	public List<TradingJournalEntity> getAllEntries() {
		return Optional.of(journalRepo.findAll())
				.filter(list -> !list.isEmpty())
				.orElseThrow(() -> new NullObjectException("List Is Empty"));
	}

	@Override
	public TradingJournalEntity createEntry(TradingJournalEntity entry) {
		logger.info("saving the entity");
		return Optional.ofNullable(entry)
				.map((s)->journalRepo.save(s))
				.orElseThrow(()-> new NullObjectException("null obejct"));
		
	}

	@Override
	public TradingJournalEntity getEntryById(Long id) {
		TradingJournalEntity entryById = journalRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Id Not Found " + id));
		return entryById;
	}

	@Override
	public TradingJournalEntity updateEntry(Long id, TradingJournalEntity entry) {
		
		TradingJournalEntity entryById = journalRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Id Not Found " + id));
		
		entryById.setAssetType(entry.getAssetType());
		entryById.setStrategy(entry.getStrategy());
		entryById.setEntryOrExit(entry.getEntryOrExit());
		entryById.setNotes(entry.getNotes());
		entryById.setEntrySignal(entry.getEntrySignal());
		entryById.setRrRatio(entry.getRrRatio());
		entryById.setSlSet(entry.getSlSet());
		entryById.setNewsImpact(entry.getNewsImpact());
		entryById.setVolatilityCheck(entry.getVolatilityCheck());
		entryById.setTrendDirection(entry.getTrendDirection());
		entryById.setSupportOrResistance(entry.getSupportOrResistance());
		entryById.setTrendConfirmation(entry.getTrendConfirmation());
		
		return entryById;
	}

	@Override
	public void deleteEntry(Long id) {
		TradingJournalEntity entryById = journalRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Id Not Found " + id));
		
		journalRepo.delete(entryById);
		
		//return "successfully deleted id " + id;

	}

}
