package br.com.zenon.customer;

import java.math.BigDecimal;

public record OriginCustomer (String nameOrig, BigDecimal oldBalanceOrg, BigDecimal newBalanceOrg) {
}