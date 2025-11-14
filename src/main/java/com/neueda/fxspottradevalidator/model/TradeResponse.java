package com.neueda.fxspottradevalidator.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class TradeResponse {

    private UUID id;
    private boolean valid;
    private List<Exception> exceptions;
    private LocalDate settlementDate;

    public TradeResponse() {
        this.exceptions = new ArrayList<>();
    }

    public TradeResponse(UUID id, boolean valid, List<Exception> exceptions, LocalDate settlementDate) {
        this.id = id;
        this.valid = valid;
        this.exceptions = exceptions != null ? exceptions : new ArrayList<>();
        this.settlementDate = settlementDate;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public List<Exception> getExceptions() {
        return exceptions;
    }

    public void setExceptions(List<Exception> exceptions) {
        this.exceptions = exceptions;
    }

    public void addException(Exception e) {
        this.exceptions.add(e);
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TradeResponse that = (TradeResponse) o;
        return valid == that.valid && Objects.equals(id, that.id) && Objects.equals(exceptions, that.exceptions) && Objects.equals(settlementDate, that.settlementDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, valid, exceptions, settlementDate);
    }

    @Override
    public String toString() {
        return "TradeResponse{" +
                "id=" + id +
                ", valid=" + valid +
                ", exceptions=" + exceptions +
                ", settlementDate=" + settlementDate +
                '}';
    }


}
