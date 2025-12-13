package net.youssouf.eventssourcingcsrsaxon.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.youssouf.eventssourcingcsrsaxon.enums.OperationType;

import java.time.Instant;
import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AccountOperation {
    @Id @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long Id;
    private Instant date;
    private double amount ;
    private OperationType type ;
    private String currency ;
    @ManyToOne
    private Account account;
}
