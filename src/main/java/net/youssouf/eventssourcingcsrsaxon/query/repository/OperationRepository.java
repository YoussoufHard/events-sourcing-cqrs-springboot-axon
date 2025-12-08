package net.youssouf.eventssourcingcsrsaxon.query.repository;

import net.youssouf.eventssourcingcsrsaxon.query.entities.Account;
import net.youssouf.eventssourcingcsrsaxon.query.entities.AccountOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperationRepository extends JpaRepository<AccountOperation,Long> {
    List<AccountOperation> findByAccountId(String id);
}
