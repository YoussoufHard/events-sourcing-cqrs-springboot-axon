package net.youssouf.eventssourcingcsrsaxon.commands.controllers;

import net.youssouf.eventssourcingcsrsaxon.commands.commands.AddAccountCommand;
import net.youssouf.eventssourcingcsrsaxon.commands.commands.CreditAccountCommand;
import net.youssouf.eventssourcingcsrsaxon.commands.commands.DebitAccountCommand;
import net.youssouf.eventssourcingcsrsaxon.commands.commands.UpdateAccountStatusCommand;
import net.youssouf.eventssourcingcsrsaxon.commands.dtos.AddNewAccountRequestDTO;
import net.youssouf.eventssourcingcsrsaxon.commands.dtos.CreditAccountRequestDTO;
import net.youssouf.eventssourcingcsrsaxon.commands.dtos.DebitAccountRequestDTO;
import net.youssouf.eventssourcingcsrsaxon.commands.dtos.UpdateAccountStatusRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("commands/accounts")
public class AccountCommandController {

    private CommandGateway commandGateway ;
    private EventStore eventStore;

    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody   AddNewAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(),
                request.currency()
        ));
        return response ;
    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody   CreditAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new CreditAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response ;
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new DebitAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response ;
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateAccountStatusRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new UpdateAccountStatusCommand(
                request.accountId(),
                request.status()
        ));
        return response ;
    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception){
        return exception.getMessage();
    }

    @GetMapping("/events/{accountId}")
    public Stream eventStore(@PathVariable String accountId){
        return eventStore.readEvents(accountId).asStream();
    }
//    @GetMapping("/accountAggregate")
//    public AccountAggregate accountAggregate(){
//        return accountAggregate;
//    }

}
