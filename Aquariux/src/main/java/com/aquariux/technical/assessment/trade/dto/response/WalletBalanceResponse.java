package com.aquariux.technical.assessment.trade.dto.response;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class WalletBalanceResponse {
	private String symbol;
	private String name;
	private BigDecimal balance;

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

}