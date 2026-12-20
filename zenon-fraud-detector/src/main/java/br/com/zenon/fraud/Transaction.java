package br.com.zenon.fraud;

import br.com.zenon.customer.DestinyCustomer;
import br.com.zenon.customer.OriginCustomer;

import java.math.BigDecimal;

public record Transaction(int step, String type, BigDecimal amount, OriginCustomer originCustomer,
                          DestinyCustomer destinyCustomer, boolean isFraud, boolean isFlaggedFraud) {

    public enum type {
        PAYMENT,TRANSFER,CASH_IN,CASH_OUT,DEBIT;
    }
}
