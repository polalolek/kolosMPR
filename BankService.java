package com.example.s34551Bank.service;

import com.example.s34551Bank.model.Client;
import com.example.s34551Bank.model.DepositResponse;
import com.example.s34551Bank.model.TransactionStatus;
import com.example.s34551Bank.model.TransferResponse;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BankService {
    private Map<Integer, Client> clients = new HashMap<>();
    private int nextID = 1;

    public int registerClient(Double initialBalance) {
        int clientID = nextID++;
        Client client = new Client(clientID, initialBalance);
        clients.put(clientID, client);
        return clientID;
    }

    public TransferResponse makeTransfer(int clientId, Double amount){
        Client client = clients.get(clientId);

        if (client == null) {
            return new TransferResponse(TransactionStatus.DECLINED, 0, "Client not found");
        }
        if (client.getBalance() < amount) {
            return new TransferResponse(TransactionStatus.DECLINED, client.getBalance(), "Insufficient balance");
        }
        double newBalance = client.getBalance() - amount;
        client.setBalance(newBalance);
        return new TransferResponse(TransactionStatus.ACCEPTED, newBalance, "Transfer accepted");

    }

    public DepositResponse depositMoney(int clientId, Double amount){
        Client client = clients.get(clientId);
        if (client == null) {
            return new DepositResponse(TransactionStatus.DECLINED, 0, "Client not found");
        }
        double newBalance = client.getBalance() + amount;
        client.setBalance(newBalance);
        return new DepositResponse(TransactionStatus.ACCEPTED, newBalance, "Deposit accepted");
    }

    public Client getClient(int ClientId){
        return clients.get(ClientId);
    }
}
