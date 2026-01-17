package com.example.s34551Bank.model;

public class Client {
    private int id;
    private double balance;

    public Client(int id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBalance() {
            return balance;
        }

    public void setBalance(double balance) {
            this.balance = balance;
        }
    }

