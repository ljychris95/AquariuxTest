package com.aquariux.technical.assessment.trade.entity;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CryptoPair {
    private Long id;
    private Long baseSymbolId;
    private Long quoteSymbolId;
    private String pairName;
    private Boolean active;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getBaseSymbolId() {
		return baseSymbolId;
	}
	public void setBaseSymbolId(Long baseSymbolId) {
		this.baseSymbolId = baseSymbolId;
	}
	public Long getQuoteSymbolId() {
		return quoteSymbolId;
	}
	public void setQuoteSymbolId(Long quoteSymbolId) {
		this.quoteSymbolId = quoteSymbolId;
	}
	public String getPairName() {
		return pairName;
	}
	public void setPairName(String pairName) {
		this.pairName = pairName;
	}
	public Boolean getActive() {
		return active;
	}
	public void setActive(Boolean active) {
		this.active = active;
	}
}