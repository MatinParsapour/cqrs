package com.dastan.cqrs.command.api;

import lombok.Value;

import java.util.UUID;

@Value
public class RedeemEvent {

    UUID id;
    int amount;

}
