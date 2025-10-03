package com.dastan.cqrs.command.api;

import lombok.Value;

import java.util.UUID;

@Value
public class IssueEvent {

    UUID id;
    int amount;
}
