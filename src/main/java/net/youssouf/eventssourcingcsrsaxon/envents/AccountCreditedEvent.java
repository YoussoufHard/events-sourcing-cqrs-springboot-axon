package net.youssouf.eventssourcingcsrsaxon.envents;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.youssouf.eventssourcingcsrsaxon.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountCreditedEvent {
    private String accountId;
    private double amount;
    private String currency;
}
