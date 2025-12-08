package net.youssouf.eventssourcingcsrsaxon.query.repository;

import net.youssouf.eventssourcingcsrsaxon.query.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,String> {
}
