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
		public long getId() {
			return id;
		}
		public void setId(long id) {
			this.id = id;
		}
		public String getAssetType() {
			return assetType;
		}
		public void setAssetType(String assetType) {
			this.assetType = assetType;
		}
		public String getStrategy() {
			return strategy;
		}
		public void setStrategy(String strategy) {
			this.strategy = strategy;
		}
		public long getEntryOrExit() {
			return entryOrExit;
		}
		public void setEntryOrExit(long entryOrExit) {
			this.entryOrExit = entryOrExit;
		}
		public String getNotes() {
			return notes;
		}
		public void setNotes(String notes) {
			this.notes = notes;
		}
		public String getEntrySignal() {
			return entrySignal;
		}
		public void setEntrySignal(String entrySignal) {
			this.entrySignal = entrySignal;
		}
		public float getRrRatio() {
			return rrRatio;
		}
		public void setRrRatio(float rrRatio) {
			this.rrRatio = rrRatio;
		}
		public String getSlSet() {
			return slSet;
		}
		public void setSlSet(String slSet) {
			this.slSet = slSet;
		}
		public String getNewsImpact() {
			return newsImpact;
		}
		public void setNewsImpact(String newsImpact) {
			this.newsImpact = newsImpact;
		}
		public String getVolatilityCheck() {
			return volatilityCheck;
		}
		public void setVolatilityCheck(String volatilityCheck) {
			this.volatilityCheck = volatilityCheck;
		}
		public String getTrendDirection() {
			return trendDirection;
		}
		public void setTrendDirection(String trendDirection) {
			this.trendDirection = trendDirection;
		}
		public String getSupportOrResistance() {
			return supportOrResistance;
		}
		public void setSupportOrResistance(String supportOrResistance) {
			this.supportOrResistance = supportOrResistance;
		}
		public String getTrendConfirmation() {
			return TrendConfirmation;
		}
		public void setTrendConfirmation(String trendConfirmation) {
			TrendConfirmation = trendConfirmation;
		}
	
		
}
