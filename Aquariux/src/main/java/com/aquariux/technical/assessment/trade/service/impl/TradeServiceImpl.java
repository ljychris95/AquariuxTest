package com.aquariux.technical.assessment.trade.service.impl;

import com.aquariux.technical.assessment.trade.dto.internal.UserWalletDto;
import com.aquariux.technical.assessment.trade.dto.request.TradeRequest;
import com.aquariux.technical.assessment.trade.dto.response.TradeResponse;
import com.aquariux.technical.assessment.trade.entity.UserWallet;
import com.aquariux.technical.assessment.trade.enums.TradeType;
import com.aquariux.technical.assessment.trade.mapper.CryptoPairMapper;
import com.aquariux.technical.assessment.trade.mapper.TradeMapper;
import com.aquariux.technical.assessment.trade.mapper.UserWalletMapper;
import com.aquariux.technical.assessment.trade.service.PriceServiceInterface;
import com.aquariux.technical.assessment.trade.service.TradeServiceInterface;
import com.aquariux.technical.assessment.trade.service.WalletServiceInterface;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TradeServiceImpl implements TradeServiceInterface {

	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(TradeServiceImpl.class);
    private final TradeMapper tradeMapper = null;
    private final WalletServiceInterface walletService = null;
    private final PriceServiceInterface priceService = null;    
    private final TradeServiceInterface tradeService = null;
    
    UserWallet userWallet = new UserWallet();
    @Override
    @Transactional
    public TradeResponse executeTrade(TradeRequest tradeRequest) {
        // TODO: Implement the core trading engine
        // What should happen when a user executes a trade?
    	
        
    	try {
    		
    		//BigDecimal bestPrice = priceService.getLatestBestPrices();
    		Long id = tradeRequest.getUserId();
    		
    		//UPDATE WALLET
    		userWallet.setId(id);
    		
    		userWallet.setSymbolId(tradeRequest.getCryptoPairId());
    		//walletService.getUserWalletBalances(id);
    		//userWallet.setSymbolId(tradeRequest.getTradeType());
    		
    		
    		
    		walletService.getUserWalletBalances(tradeRequest.getUserId());
    		
    		
    		
    		tradeService.executeTrade(tradeRequest);
    	} catch(Exception e ) {
    		log.info(e.getMessage());
    		
    	}
    	
    	
        throw new UnsupportedOperationException("Trade execution logic to be implemented");
    }
}