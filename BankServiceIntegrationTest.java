package com.example.s34551Bank;

import com.example.s34551Bank.model.Client;
import com.example.s34551Bank.model.DepositResponse;
import com.example.s34551Bank.model.TransactionStatus;
import com.example.s34551Bank.model.TransferResponse;
import com.example.s34551Bank.service.BankService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankServiceIntegrationTest {
    private BankService bankService;

    @BeforeEach
    void setUp() { bankService = new BankService(); }

    @Test
    void shouldCompleteFullTransactionFlow() {
        int clientId = bankService.registerClient(1000.0);

        TransferResponse transfer = bankService.makeTransfer(clientId, 300.0);
        assertEquals(TransactionStatus.ACCEPTED, transfer.getStatus());
        assertEquals(700.0, transfer.getNewBalance());

        DepositResponse deposit = bankService.depositMoney(clientId, 200.0);
        assertEquals(TransactionStatus.ACCEPTED, deposit.getStatus());
        assertEquals(900.0, deposit.getNewBalance());

        Client client = bankService.getClient(clientId);
        assertEquals(900.0, client.getBalance());
    }

    @Test
    void shouldHandleFailedTransferAndSuccessfulDeposit() {
        int clientId = bankService.registerClient(100.0);

        TransferResponse failedTransfer = bankService.makeTransfer(clientId, 200.0);
        assertEquals(TransactionStatus.DECLINED, failedTransfer.getStatus());

        DepositResponse deposit = bankService.depositMoney(clientId, 150.0);
        assertEquals(TransactionStatus.ACCEPTED, deposit.getStatus());

        Client client = bankService.getClient(clientId);
        assertEquals(250.0, client.getBalance());
    }
}
