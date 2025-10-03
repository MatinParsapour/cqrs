package com.dastan.cqrs.command.impl;

import com.dastan.cqrs.command.api.IssueCmd;
import com.dastan.cqrs.command.api.IssueEvent;
import com.dastan.cqrs.command.api.RedeemCmd;
import com.dastan.cqrs.command.api.RedeemEvent;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.springframework.context.annotation.Profile;

import java.util.UUID;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@NoArgsConstructor
@Slf4j
@Profile("command")
public class GiftCard {

    @AggregateIdentifier
    private UUID id;

    private int remainingValue;

    @CommandHandler
    public GiftCard(IssueCmd cmd) {
        log.info("handling {}", cmd);
        if (cmd.getAmount() <= 0) throw new IllegalArgumentException("amount <= 0");
        apply(new IssueEvent(cmd.getId(), cmd.getAmount()));
    }

    @CommandHandler
    public void handle(RedeemCmd cmd) {
        log.info("handling {}", cmd);
        if (cmd.getAmount() <= 0) throw new IllegalArgumentException("amount <= 0");
        if (cmd.getAmount() > remainingValue) throw new IllegalArgumentException("amound > remaining");
        apply(new RedeemEvent(cmd.getId(), cmd.getAmount()));
    }

    @EventSourcingHandler
    public void on(IssueEvent event) {
        log.info("applying {}", event);
        id = event.getId();
        remainingValue = event.getAmount();
    }

    @EventSourcingHandler
    public void on(RedeemEvent event) {
        log.info("applying {}", event);
        remainingValue -= event.getAmount();
    }

}
