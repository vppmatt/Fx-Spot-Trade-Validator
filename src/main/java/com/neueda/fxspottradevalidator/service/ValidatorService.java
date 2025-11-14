package com.neueda.fxspottradevalidator.service;

import com.neueda.fxspottradevalidator.Exceptions.InvalidIdException;
import com.neueda.fxspottradevalidator.model.TradeRequest;
import com.neueda.fxspottradevalidator.model.TradeResponse;
import org.springframework.stereotype.Service;

@Service
public class ValidatorService {

    public TradeResponse validate(TradeRequest request) {
        TradeResponse tradeResponse =  new TradeResponse();
        tradeResponse.setId(request.getId());
        tradeResponse.setValid(true);
        if (request.getId() == null) {
            tradeResponse.addException(new InvalidIdException());
            tradeResponse.setValid(false);
        }
        return tradeResponse;
    }
}
