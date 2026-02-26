package com.aquariux.technical.assessment.trade.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.aquariux.technical.assessment.trade.entity.CryptoPair;
import com.aquariux.technical.assessment.trade.enums.TradeType;
import lombok.Data;

@Data
public class TradeRequest {
    private Long userId;
    private TradeType tradeType;
    private CryptoPair cryptoPairId;
    private BigDecimal quantity;
    private BigDecimal price;
    private BigDecimal totalAmount;
    private LocalDateTime tradeTime;
    
    // TODO: What information do you need to execute a trade?

	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public TradeType getTradeType() {
		return tradeType;
	}
	public void setTradeType(TradeType tradeType) {
		this.tradeType = tradeType;
	}
	public CryptoPair getCryptoPairId() {
		return cryptoPairId;
	}
	public void setCryptoPairId(CryptoPair cryptoPairId) {
		this.cryptoPairId = cryptoPairId;
	}
	public BigDecimal getQuantity() {
		return quantity;
	}
	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	public LocalDateTime getTradeTime() {
		return tradeTime;
	}
	public void setTradeTime(LocalDateTime tradeTime) {
		this.tradeTime = tradeTime;
	}
    
    
    
    
    
    
    
}