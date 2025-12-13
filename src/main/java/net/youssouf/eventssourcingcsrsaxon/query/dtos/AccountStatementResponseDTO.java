package net.youssouf.eventssourcingcsrsaxon.query.dtos;

import net.youssouf.eventssourcingcsrsaxon.query.entities.Account;
import net.youssouf.eventssourcingcsrsaxon.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementResponseDTO (
    Account account , List<AccountOperation> operations
) {
}
