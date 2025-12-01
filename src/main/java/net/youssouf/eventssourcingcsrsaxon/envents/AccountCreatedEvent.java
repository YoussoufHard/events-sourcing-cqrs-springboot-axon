package net.youssouf.eventssourcingcsrsaxon.envents;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.youssouf.eventssourcingcsrsaxon.enums.AccountStatus;
@Getter @AllArgsConstructor
public class AccountCreatedEvent {
    private String accountId;
    private double initialBalance;
    private AccountStatus accountStatus;
    private String currency;
}
