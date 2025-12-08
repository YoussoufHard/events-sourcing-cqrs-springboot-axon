package net.youssouf.eventssourcingcsrsaxon.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.youssouf.eventssourcingcsrsaxon.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class UpdateAccountStatusCommand {
    @TargetAggregateIdentifier
    private String id ;
    private AccountStatus status;
}
