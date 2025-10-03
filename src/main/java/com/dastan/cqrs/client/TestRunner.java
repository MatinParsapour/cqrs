package com.dastan.cqrs.client;

import com.dastan.cqrs.command.api.IssueCmd;
import com.dastan.cqrs.command.api.RedeemCmd;
import com.dastan.cqrs.query.GiftCardSummary;
import com.dastan.cqrs.query.GiftCardSummaryQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
@Profile("client")
public class TestRunner implements CommandLineRunner {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;


    @Override
    public void run(String... args) throws Exception {
        UUID id = UUID.randomUUID();

        log.info("Sending issue cmd");
        commandGateway.sendAndWait(new IssueCmd(id, 100));

        log.info("Sending redeem cmd");
        commandGateway.sendAndWait(new RedeemCmd(id, 40));

        log.info("Sending redeem cmd");
        commandGateway.sendAndWait(new RedeemCmd(id, 30));

        Thread.sleep(5000);
        log.info("Querying");
        GiftCardSummary summary = queryGateway.query(new GiftCardSummaryQuery(id), ResponseTypes.instanceOf(GiftCardSummary.class)).join();
        log.info("Summary queried {}", summary);

    }
}
