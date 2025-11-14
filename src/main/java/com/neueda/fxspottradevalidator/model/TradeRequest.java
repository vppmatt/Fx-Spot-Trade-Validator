package com.neueda.fxspottradevalidator.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class TradeRequest {

    private UUID id;
    private LocalDate tradeDate;
    private String currency1;
    private String currency2;
    private Direction direction;
    private double amount;
    private String counterparty;

    public TradeRequest() {}

    public TradeRequest(UUID id, LocalDate tradeDate, String currency1, String currency2, Direction direction, double amount, String counterparty) {
        this.id = id;
        this.tradeDate = tradeDate;
        this.currency1 = currency1;
        this.currency2 = currency2;
        this.direction = direction;
        this.amount = amount;
        this.counterparty = counterparty;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDate getTradeDate() {
        return tradeDate;
    }

    public void setTradeDate(LocalDate tradeDate) {
        this.tradeDate = tradeDate;
    }

    public String getCurrency1() {
        return currency1;
    }

    public void setCurrency1(String currency1) {
        this.currency1 = currency1;
    }

    public String getCurrency2() {
        return currency2;
    }

    public void setCurrency2(String currency2) {
        this.currency2 = currency2;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TradeRequest that = (TradeRequest) o;
        return Double.compare(that.amount, amount) == 0 &&
                Objects.equals(id, that.id) &&
                Objects.equals(tradeDate, that.tradeDate) &&
                Objects.equals(currency1, that.currency1) &&
                Objects.equals(currency2, that.currency2) &&
                direction == that.direction &&
                Objects.equals(counterparty, that.counterparty);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, tradeDate, currency1, currency2, direction, amount, counterparty);
    }

    @Override
    public String toString() {
        return "TradeRequest{" +
                "id=" + id +
                ", tradeDate=" + tradeDate +
                ", currency1='" + currency1 + '\'' +
                ", currency2='" + currency2 + '\'' +
                ", direction=" + direction +
                ", amount=" + amount +
                ", counterparty='" + counterparty + '\'' +
                '}';
    }
}
