package com.tradingjournal.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class TradingJournalEntity {
		
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
		private long id;
		private String assetType;
		private String strategy;
		private long entryOrExit;
		private String notes;
		private String entrySignal;
		private float rrRatio;
		private String slSet;
		private String newsImpact;
		private String volatilityCheck;
		private String trendDirection;
		private String supportOrResistance;
		private String TrendConfirmation;
	
}
