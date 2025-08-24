package ru.netology.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.netology.exceptions.InputDataException;
import ru.netology.model.ConfirmOperationRequest;
import ru.netology.model.TransferRequest;
import ru.netology.model.TransferResponse;
import ru.netology.service.TransferService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@AllArgsConstructor
public class TransferController {
    public final TransferService service;

    @PostMapping("/transfer")
    public TransferResponse transfer(@RequestBody TransferRequest transferRequest) {
        return service.transfer(transferRequest);
    }

    @PostMapping("/confirmOperation")
    public TransferResponse confirmOperation(@RequestBody ConfirmOperationRequest confirmOperationRequest) {
        return service.confirmOperation(confirmOperationRequest);
    }

    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    @ExceptionHandler(InputDataException.class)
    public String HandlerInvalidCredentials(InputDataException ex) {
        return ex.getMessage();
    }
}