package com.aquariux.technical.assessment.trade.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.aquariux.technical.assessment.trade.entity.CryptoPair;
import com.aquariux.technical.assessment.trade.entity.CryptoPrice;
import com.aquariux.technical.assessment.trade.entity.Trade;

@Mapper
public interface TradeMapper {
    
    // TODO: What database operations do you need for trading?
    // Feel free to add multiple methods, complex queries, or additional mapper interfaces as needed
	
	
	// transaction history
	@Select("""
            SELECT T.trade_type, CRYP.pair_name, T.quantity, T.price , T.total_amount, T.trade_time 
            FROM TRADES T
            LEFT JOIN CRYPTO_PAIRS CRYP ON T.crypto_pair_id = CRYP.id
            LEFT JOIN users on T.user_id = users.user_id
            WHERE users.user_id = #{userId}
            """)
    List<Trade> findById(Long userId);
	
	// insert trade
	@Insert("""
			INSERT INTO TRADES T (ID, USER_ID, CRYPTO_PAIR_ID, TRADE_TYPE, QUANTITY, PRICE, TOTAL_AMOUNT, TRADE_TIME)
			VALUES (#{Id}, #{cryptoPairId},#{trade_type},#{quantity},#{price},#{total_amount},#{trade_time},)
			""")
	void insertTrade(CryptoPrice cryptoPrice, CryptoPair cryptoPair);

	

}