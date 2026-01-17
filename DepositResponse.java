package com.example.s34551Bank.model;

public class DepositResponse {
    private TransactionStatus status;
    private double newBalance;
    private String message;

    public DepositResponse(TransactionStatus status, double newBalance, String message) {
        this.status = status;
        this.newBalance = newBalance;
        this.message = message;
    }
    public TransactionStatus getStatus(){
        return status;
    }
    public void SetStatus(TransactionStatus status){
        this.status = status;
    }
    public double getNewBalance(){
        return newBalance;
    }
    public void SetNewBalance(double newBalance){
        this.newBalance = newBalance;
    }
    public String getMessage(){
        return message;
    }
    public void SetMessage(String message){
        this.message = message;
    }

}
