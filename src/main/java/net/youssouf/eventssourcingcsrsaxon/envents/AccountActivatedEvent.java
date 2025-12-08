package net.youssouf.eventssourcingcsrsaxon.envents;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.youssouf.eventssourcingcsrsaxon.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountActivatedEvent {
    private String accountId;
    private AccountStatus accountStatus;
}
