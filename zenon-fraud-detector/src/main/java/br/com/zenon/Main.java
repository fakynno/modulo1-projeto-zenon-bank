package br.com.zenon;

import br.com.zenon.customer.DestinyCustomer;
import br.com.zenon.customer.OriginCustomer;
import br.com.zenon.fraud.Transaction;

import java.math.BigDecimal;

public class Main {
    static void main() {

        OriginCustomer origin1 = new OriginCustomer("C1231006815", new BigDecimal("170136.0"),
                new BigDecimal("160296.36"));
        DestinyCustomer destiny1 = new DestinyCustomer("M1979787155", new BigDecimal("0.0"),
                new BigDecimal("0.0"));
        Transaction transaction1 = new Transaction(1, Transaction.type.PAYMENT.name(), new BigDecimal("9839.64"),
                origin1, destiny1, false, false);

        OriginCustomer origin2 = new OriginCustomer("C1280323807", new BigDecimal("850002.52"),
                new BigDecimal("0.0"));
        DestinyCustomer destiny2 = new DestinyCustomer("C873221189", new BigDecimal("6510099.11"),
                new BigDecimal("7360101.63"));

        Transaction transaction2 = new Transaction(743, Transaction.type.CASH_OUT.name(),
                new BigDecimal("850002.52"), origin2, destiny2, true, false);


        IO.println(transaction1.toString());

        IO.println(transaction2.toString());

        IO.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            IO.println("i = " + i);
        }
    }
}
