package net.youssouf.eventssourcingcsrsaxon.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.youssouf.eventssourcingcsrsaxon.commands.commands.AddAccountCommand;
import net.youssouf.eventssourcingcsrsaxon.commands.commands.CreditAccountCommand;
import net.youssouf.eventssourcingcsrsaxon.commands.commands.DebitAccountCommand;
import net.youssouf.eventssourcingcsrsaxon.commands.commands.UpdateAccountStatusCommand;
import net.youssouf.eventssourcingcsrsaxon.enums.AccountStatus;
import net.youssouf.eventssourcingcsrsaxon.envents.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private  double balance ;
    private AccountStatus status;
    //pour Axon
    public AccountAggregate() {}

    @CommandHandler
    public AccountAggregate(AddAccountCommand command){
        log.info("################ AddAccountCommand Received ##########################");
        if(command.getInitialBalance()<=0) throw new IllegalArgumentException("Balance must be positive");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getId(),
                command.getInitialBalance(),
                AccountStatus.CREATED,
                command.getCurrency()
        )) ;

        AggregateLifecycle.apply(new AccountActivatedEvent(
                command.getId(),
                AccountStatus.ACTIVATED
        )) ;

    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("################ AddAccountCommand occured ##########################");
        this.accountId= event.getAccountId();
        this.balance= event.getInitialBalance();
        this.status = event.getAccountStatus();
    }

    @EventSourcingHandler
    public void on(AccountActivatedEvent event){
        log.info("################ AddAccountCommand occured ##########################");
        this.accountId= event.getAccountId();
        this.status = event.getAccountStatus();
    }

    @CommandHandler
    public void handle(CreditAccountCommand command){
        log.info("################ AddAccountCommand Received ##########################");
        if (!status.equals(AccountStatus.ACTIVATED)) throw  new RuntimeException("TheAccount"+command.getId()+" Is not activated");
        if(command.getAmount()<=0) throw new IllegalArgumentException("Amount must be positive");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        )) ;
    }

    @EventSourcingHandler
    public void on(AccountCreditedEvent event){
        log.info("################ AddAccountCommand occured ##########################");
        this.accountId= event.getAccountId();
        this.balance= this.balance+event.getAmount();
    }

    @CommandHandler
    public void handle(DebitAccountCommand command){
        log.info("################ DebitAccountCommand Received ##########################");
        if (!status.equals(AccountStatus.ACTIVATED)) throw  new RuntimeException("TheAccount"+command.getId()+" Is not activated");
        if (balance<command.getAmount()) throw  new RuntimeException("Balance Not sufficient");
        if(command.getAmount()<=0) throw new IllegalArgumentException("Amount must be positive");
        AggregateLifecycle.apply(new AccountDebitedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        )) ;
    }

    @EventSourcingHandler
    public void on(AccountDebitedEvent event){
        log.info("################ AddAccountCommand occured ##########################");
        this.accountId= event.getAccountId();
        this.balance= this.balance - event.getAmount();
    }

    @CommandHandler
    public void handle(UpdateAccountStatusCommand command){
        log.info("################ UpdateAccountStatusCommand Received ##########################");
        if (command.getStatus()==status) throw  new RuntimeException("Thus Account"+command.getId()+" Is already"+command.getStatus());
        AggregateLifecycle.apply(new AccountStatusUpdatedEvent(
                command.getId(),
                command.getStatus()
        )) ;
    }

    @EventSourcingHandler
    public void on(AccountStatusUpdatedEvent event){
        log.info("################ AddAccountCommand occured ##########################");
        this.accountId= event.getAccountId();
        this.status=event.getStatus();
    }
}
