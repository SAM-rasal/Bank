package com.transflower;


public class Account {
    public String accountNumber;
    private double balance;
    private String accountHolderName;
    private String accountType;
    private int phoneNumber;

    public Account(String accountNumber, double initialBalance, String accountHolderName, String accountType, int phoneNumber) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        this.phoneNumber = phoneNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }
    public String getAccountType() {
        return accountType;
    }
    public int getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
               ", Holder Name: " + accountHolderName +
               ", Balance: " + balance +
               ", Type: " + accountType +
               ", Phone: " + phoneNumber;
    }

    public class SavingAccount extends Account {
        private double interestRate;

        public SavingAccount(String accountNumber, double initialBalance, String accountHolderName, int phoneNumber, double interestRate) {
            super(accountNumber, initialBalance, accountHolderName, "Saving", phoneNumber);
            this.interestRate = interestRate;
        }

        public double getInterestRate() {
            return interestRate;
        }
    }

    public class CurrentAccount extends Account {
        private double currentBalance;

        public CurrentAccount(String accountNumber, double initialBalance, String accountHolderName, int phoneNumber, double currentBalance) {
            super(accountNumber, initialBalance, accountHolderName, "Current", phoneNumber);
            this.currentBalance = currentBalance;
        }
        public double getCurrentBalance() {
            return currentBalance;
        }
    }
}

