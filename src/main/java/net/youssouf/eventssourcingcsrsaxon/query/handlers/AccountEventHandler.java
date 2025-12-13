package net.youssouf.eventssourcingcsrsaxon.query.handlers;

import jdk.jfr.Event;
import lombok.extern.slf4j.Slf4j;
import net.youssouf.eventssourcingcsrsaxon.enums.OperationType;
import net.youssouf.eventssourcingcsrsaxon.envents.*;
import net.youssouf.eventssourcingcsrsaxon.query.entities.Account;
import net.youssouf.eventssourcingcsrsaxon.query.entities.AccountOperation;
import net.youssouf.eventssourcingcsrsaxon.query.repository.AccountRepository;
import net.youssouf.eventssourcingcsrsaxon.query.repository.OperationRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AccountEventHandler {

    private AccountRepository accountRepository ;
    private  OperationRepository operationRepository ;
    private QueryUpdateEmitter queryUpdateEmitter;

    public AccountEventHandler(AccountRepository accountRepository, OperationRepository operationRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage eventMessage){
        log.info("============================= Query Side AccountCreatedEvent ==================");
        Account account = Account.builder()
                .Id(event.getAccountId())
                .balance(event.getInitialBalance())
                .status(event.getAccountStatus())
                .createdAt(eventMessage.getTimestamp())
                .currency(event.getCurrency())
                .build();
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountActivatedEvent event){
        log.info("============================= Query Side AccountActivatedEvent ==================");

        Account account = accountRepository.findById(event.getAccountId()).orElseThrow(() -> new RuntimeException("Account not found for id: " + event.getAccountId()));
        account.setStatus(event.getAccountStatus());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountStatusUpdatedEvent event){
        log.info("============================= Query Side AccountStatusUpdatedEvent ==================");

        Account account = accountRepository.findById(event.getAccountId()).orElseThrow(() -> new RuntimeException("Account not found for id: " + event.getAccountId()));
        account.setStatus(event.getStatus());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountDebitedEvent event, EventMessage eventMessage){
        log.info("============================= Query Side AccountDebitedEvent ==================");

        Account account = accountRepository.findById(event.getAccountId()).orElseThrow(() -> new RuntimeException("Account not found for id: " + event.getAccountId()));
        AccountOperation accountOperation = AccountOperation.builder()
                .amount(event.getAmount())
                .date(eventMessage.getTimestamp())
                .type(OperationType.DEBIT)
                .currency(account.getCurrency())
                .account(account)
                .build();
        operationRepository.save(accountOperation);
        queryUpdateEmitter.emit(e->true, accountOperation);
        // apres enregistement de l'operation on met à jour le solde
        account.setBalance(account.getBalance() - event.getAmount());
        accountRepository.save(account);
    }

    @EventHandler
    public void on(AccountCreditedEvent event, EventMessage eventMessage){
        log.info("============================= Query Side AccountCreditedEvent ==================");

        Account account = accountRepository.findById(event.getAccountId()).orElseThrow(() -> new RuntimeException("Account not found for id: " + event.getAccountId()));
        AccountOperation accountOperation = AccountOperation.builder()
                .amount(event.getAmount())
                .date(eventMessage.getTimestamp())
                .type(OperationType.CREDIT)
                .currency(account.getCurrency())
                .account(account)
                .build();
        operationRepository.save(accountOperation);
        // apres enregistement de l'operation on met à jour le solde
        account.setBalance(account.getBalance() + event.getAmount());
        accountRepository.save(account);
        queryUpdateEmitter.emit(e->true, accountOperation);

    }
}
