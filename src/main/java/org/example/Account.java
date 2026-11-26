package org.example;

public class Account {
    private String owner;
    private int amount;

    public Account(String owner, int amount){
        this.owner = owner;
        this.amount = amount;
    }

    public String getOwner(){
        return this.owner;
    }

    public int getAmount() {
        return amount;
    }

    public int creditAccount(int money){
        this.amount+=money;

        return this.amount;
    }

    public int debitAccount(int money){
        if(money > this.amount){
            System.out.println("Solde insuffisante!");
            return this.amount;
        }
        this.amount-=money;

        return this.amount;
    }
}
