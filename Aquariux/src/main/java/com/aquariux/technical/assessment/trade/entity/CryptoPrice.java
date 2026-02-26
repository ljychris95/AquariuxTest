package com.aquariux.technical.assessment.trade.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CryptoPrice {
    private Long id;
    private Long cryptoPairId;
    private BigDecimal bidPrice;
    private BigDecimal askPrice;
    private String bidSource;
    private String askSource;
    private LocalDateTime createdAt;
    private String pairName;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getCryptoPairId() {
		return cryptoPairId;
	}
	public void setCryptoPairId(Long cryptoPairId) {
		this.cryptoPairId = cryptoPairId;
	}
	public BigDecimal getBidPrice() {
		return bidPrice;
	}
	public void setBidPrice(BigDecimal bidPrice) {
		this.bidPrice = bidPrice;
	}
	public BigDecimal getAskPrice() {
		return askPrice;
	}
	public void setAskPrice(BigDecimal askPrice) {
		this.askPrice = askPrice;
	}
	public String getBidSource() {
		return bidSource;
	}
	public void setBidSource(String bidSource) {
		this.bidSource = bidSource;
	}
	public String getAskSource() {
		return askSource;
	}
	public void setAskSource(String askSource) {
		this.askSource = askSource;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public String getPairName() {
		return pairName;
	}
	public void setPairName(String pairName) {
		this.pairName = pairName;
	}
    
    
}