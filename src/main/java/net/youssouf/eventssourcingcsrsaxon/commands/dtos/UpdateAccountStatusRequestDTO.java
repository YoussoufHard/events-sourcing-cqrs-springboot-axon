package net.youssouf.eventssourcingcsrsaxon.commands.dtos;

import net.youssouf.eventssourcingcsrsaxon.enums.AccountStatus;

public record UpdateAccountStatusRequestDTO(String accountId,
                                            AccountStatus status){

}
