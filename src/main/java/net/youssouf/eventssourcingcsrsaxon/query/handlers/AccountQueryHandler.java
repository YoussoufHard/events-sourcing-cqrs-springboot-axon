package net.youssouf.eventssourcingcsrsaxon.query.handlers;

import net.youssouf.eventssourcingcsrsaxon.query.dtos.AccountStatementResponseDTO;
import net.youssouf.eventssourcingcsrsaxon.query.entities.Account;
import net.youssouf.eventssourcingcsrsaxon.query.entities.AccountOperation;
import net.youssouf.eventssourcingcsrsaxon.query.queries.GetAccountStatementQuery;
import net.youssouf.eventssourcingcsrsaxon.query.queries.GetAllAccountsQuery;
import net.youssouf.eventssourcingcsrsaxon.query.queries.WatchEventQuery;
import net.youssouf.eventssourcingcsrsaxon.query.repository.AccountRepository;
import net.youssouf.eventssourcingcsrsaxon.query.repository.OperationRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AccountQueryHandler {
   private AccountRepository accountRepository ;
   private OperationRepository operationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }

    @QueryHandler
    public List<Account> on(GetAllAccountsQuery query){
        return accountRepository.findAll() ;
    }


    @QueryHandler
    public AccountStatementResponseDTO on(GetAccountStatementQuery query){
        Account account = accountRepository.findById(query.getAccountId()).get();
        List<AccountOperation> operations = operationRepository.findByAccountId(query.getAccountId());
        return new AccountStatementResponseDTO(account , operations) ;
    }

    @QueryHandler
    public AccountOperation on(WatchEventQuery query){
        return AccountOperation.builder().build();
    }
}
