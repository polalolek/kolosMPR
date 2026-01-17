package com.example.s34551Bank.model;

public class TransferResponse {
    private TransactionStatus status;
    private double newBalance;
    private String message;

    public TransferResponse(TransactionStatus status, double newBalance, String message) {
        this.status = status;
        this.newBalance = newBalance;
        this.message = message;
    }
    public TransactionStatus getStatus(){
        return status;
    }
    public void setStatus(TransactionStatus status){
        this.status = status;
    }
    public double getNewBalance(){
        return newBalance;
    }
    public void setNewBalance(double newBalance){
        this.newBalance = newBalance;
    }
    public String getMessage(){
        return message;
    }
    public void setMessage(String message){
        this.message = message;
    }
}
