package com.tradingjournal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tradingjournal.model.TradingJournalEntity;
import com.tradingjournal.service.TradingJournalService;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/tj")
public class TradingJournalController {

	@Autowired
	private TradingJournalService tradingJournalService; 
	
	@PostMapping
	public ResponseEntity<TradingJournalEntity> saveEntry(@RequestBody TradingJournalEntity journalEntity){
		
		TradingJournalEntity entry = tradingJournalService.createEntry(journalEntity);
		
		return new ResponseEntity<TradingJournalEntity>(entry,HttpStatus.OK);
	}
	
	
	@GetMapping
	public ResponseEntity<List<TradingJournalEntity>> getAllEntries(){
		List<TradingJournalEntity> allEntries = tradingJournalService.getAllEntries();
		
		return new ResponseEntity<List<TradingJournalEntity>>(allEntries,HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<TradingJournalEntity> getEntryById(@PathVariable long id){
		 TradingJournalEntity entryById = tradingJournalService.getEntryById(id);
		 return new ResponseEntity<TradingJournalEntity>(entryById,HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<TradingJournalEntity> updateEntry(@PathVariable long id, @RequestBody TradingJournalEntity journalEntity) {
		TradingJournalEntity updateEntry = tradingJournalService.updateEntry(id, journalEntity);
		
		return new ResponseEntity<TradingJournalEntity>(updateEntry,HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEntry(@PathVariable long id) {
		tradingJournalService.deleteEntry(id);
		return new ResponseEntity<>("Successfully deleted id : " + id,HttpStatus.OK);
	}
	
	//if i am sending post request with id only or any exception that is comming in postman, how do i send appropriate message?
}
