package com.example.s34551Bank;

import com.example.s34551Bank.model.Client;
import com.example.s34551Bank.model.DepositResponse;
import com.example.s34551Bank.model.TransferResponse;
import com.example.s34551Bank.service.BankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class S34551BankApplication {

	public static void main(String[] args) {
		SpringApplication.run(S34551BankApplication.class, args);
	}

	@Bean
	public CommandLineRunner run(BankService bankService) {
        return args -> executeBankOperations(bankService);
    }

	void executeBankOperations(BankService bankService) {
		System.out.println("Bank operations. \n");

		int clientId1 = bankService.registerClient(1000.0);
		Client client1 = bankService.getClient(clientId1);
		System.out.println("Client: " + clientId1 + " Registered with balance: " + client1.getBalance() + " PLN.");

		int clientId2 = bankService.registerClient(500.0);
		Client client2 = bankService.getClient(clientId2);
		System.out.println("Client: " + clientId2 + " Registered with balance: " + client2.getBalance() + " PLN.");

		System.out.println("Transfer operations. \n");

		double balanceBefore1 = bankService.getClient(clientId1).getBalance();
		TransferResponse transfer1 = bankService.makeTransfer(clientId1, 300.0);
		System.out.println("Transfer from Client: " + clientId1 + " : ");
		System.out.println("  Balance before: " + balanceBefore1 + " PLN");
		System.out.println(" Amount: 300.0 PLN");
		System.out.println(" Status: " + transfer1.getStatus());
		System.out.println(" Balance after: " + transfer1.getNewBalance() + " PLN");
		System.out.println(" Message: " + transfer1.getMessage() + "\n");

		double balanceBefore2 = bankService.getClient(clientId2).getBalance();
		TransferResponse transfer2 = bankService.makeTransfer(clientId2, 800.0);
		System.out.println("Transfer from Client: " + clientId2 + " : ");
		System.out.println("  Balance before: " + balanceBefore2 + " PLN");
		System.out.println(" Amount: 800.0 PLN");
		System.out.println(" Status: " + transfer2.getStatus());
		System.out.println(" Balance after: " + transfer2.getNewBalance() + " PLN");
		System.out.println(" Message: " + transfer2.getMessage() + "\n");

		System.out.println("Deposit operations. \n");
		double balanceBefore3 = bankService.getClient(clientId2).getBalance();
		DepositResponse deposit1 = bankService.depositMoney(clientId2, 250.0);
		System.out.println("Deposit to Client " + clientId2 + ":");
		System.out.println("  Balance before: " + balanceBefore3 + " PLN");
		System.out.println("  Amount: 250.0 PLN");
		System.out.println("  Status: " + deposit1.getStatus());
		System.out.println("  Balance after: " + deposit1.getNewBalance() + " PLN");
		System.out.println("  Message: " + deposit1.getMessage() + "\n");

		DepositResponse deposit2 = bankService.depositMoney(999, 100.0);
		System.out.println("Deposit to Client 999 (non-existent)");
		System.out.println("Amount: 100.0 PLN");
		System.out.println(" Status: " + deposit2.getStatus());
		System.out.println(" Message: " + deposit2.getMessage() + "\n");

		System.out.println("Client Data");
		Client finalClient1 = bankService.getClient(clientId1);
		System.out.println("Client: " + finalClient1.getId() + " Current balance: " + finalClient1.getBalance() + " PLN");

		Client finalClient2 = bankService.getClient(clientId2);
		System.out.println("Client: " + finalClient2.getId() + " Current balance: " + finalClient2.getBalance() + " PLN");

	}
}
