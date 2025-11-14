package com.neueda.fxspottradevalidator;

import com.neueda.fxspottradevalidator.Exceptions.InvalidIdException;
import com.neueda.fxspottradevalidator.model.TradeRequest;
import com.neueda.fxspottradevalidator.model.TradeResponse;
import com.neueda.fxspottradevalidator.service.ValidatorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

public class ValidatorTests {

    //Example of a basic test - happy path

    @Test
    public void tradeResponseMustContainTheIdOfTheTradeRequest() {

        UUID id = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

        TradeRequest tradeRequest = new TradeRequest(id, null, null, null, null, 0, null);

        ValidatorService validatorService = new ValidatorService();
        TradeResponse tradeResponse = validatorService.validate(tradeRequest);

        assertEquals(id, tradeResponse.getId());
    }

    //Example of a parameterized test - happy path

    @ParameterizedTest
    @ValueSource(strings = {
        "123e4567-e89b-12d3-a456-426614174000",
        "95442e5a-aaf3-1df2-1416-969712dcdc7f",
        "f47ac10b-58cc-4372-a567-0e02b2c3d479",
        "550e8400-e29b-41d4-a716-446655440000",
        "6ba7b810-9dad-11d1-80b4-00c04fd430c8"
    })
    public void tradeResponseMustContainTheSameIdAsTheTradeRequestForVariousIds(String idString) {

        UUID id = UUID.fromString(idString);

        ValidatorService validatorService = new ValidatorService();
        TradeRequest tradeRequest = new TradeRequest(id, null, null, null, null, 0, null);
        TradeResponse tradeResponse = validatorService.validate(tradeRequest);
        assertEquals(id, tradeResponse.getId());
    }

    //Example of a basic test - error conditon

    @Test
    public void tradeResponseMustContainAnErrorIfTheIdOfTheRequestIsNull() {

        TradeRequest tradeRequest = new TradeRequest(null, null, null, null, null, 0, null);

        ValidatorService validatorService = new ValidatorService();

        TradeResponse tradeResponse = validatorService.validate(tradeRequest);

        assertEquals(1, tradeResponse.getExceptions().size());
        assertTrue(tradeResponse.getExceptions().get(0) instanceof InvalidIdException);

    }


}
