package com.dastan.cqrs.query;

import com.dastan.cqrs.command.api.IssueEvent;
import com.dastan.cqrs.command.api.RedeemEvent;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
@Profile("query")
public class SummaryProjector {

    private final EntityManager em;

    @EventHandler
    public void on(IssueEvent event) {
        log.info("projecting {}", event);
        em.persist(new GiftCardSummary(event.getId(), event.getAmount(), event.getAmount()));
    }

    @EventHandler
    public void on(RedeemEvent event) {
        log.info("projecting {}", event);
        em.find(GiftCardSummary.class, event.getId()).remainingValue -= event.getAmount();
    }

    @QueryHandler
    public GiftCardSummary handle(GiftCardSummaryQuery query) {
        return em.find(GiftCardSummary.class, query.getId());
    }
}
