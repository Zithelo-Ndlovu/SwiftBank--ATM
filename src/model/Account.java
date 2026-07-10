package model;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public abstract class Account {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private LocalDate dateOpened;
    private String accountStatus; //ACTIVE, CLOSED, FROZEN
    private boolean status;
    private String passwordHash;
    private String type;
    private int count;
    private ArrayList<Transactions> transactions = new ArrayList<>();
    
    public Account(String accountNumber, String accountHolderName, double balance, LocalDate dateOpened,
            String accountStatus,String passwordHash, String type) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.dateOpened = dateOpened;
        this.accountStatus = accountStatus;
        this.type = type;
        this.count = 0;
    }

    /*GETTERS*/
        public String getAccountNumber(){
            return accountNumber;
        }

        public String getAccountHolderName(){
            return accountHolderName;
        }

        public double getBalance(){
            return balance;
        }

        public LocalDate getDateOpened(){
            return dateOpened;
        }

        public String getAccountStatus(){
            return accountStatus;
        }

        public ArrayList<Transactions> getTransactions(){
            if (transactions == null) {
                transactions = new ArrayList<>();
            }
            return transactions;
        }

        public String getPasswordHash(){
            return passwordHash;
        }

        public String getType(){
            return type;
        }

        public int getCount(){
            return count;
        }

    /* SETTERS*/
        public void setAccountNumber(String accountNumber){
            this.accountNumber = accountNumber;
        }

        public void setAccountHolderName(String accountHolderName){
            this.accountHolderName = accountHolderName;
        }

        public void setBalance(double balance){
            this.balance = balance;
        }

        public void setDateOpened(LocalDate dateOpened){
            this.dateOpened = dateOpened;
        }

        public void setAccountStatus(String accountStatus){
            this.accountStatus = accountStatus;
        }

        public void setTransactions(ArrayList<Transactions> transactions){
            this.transactions = transactions;
        }

        public void setPasswordHash(String passwordHash){
            this.passwordHash = passwordHash;
        }

        public void setType(String type){
            this.type = type;
        }

        public void setCount(int c){
            this.count = c;
        }

    public void deposit(double  depositAmount){
        balance = balance + depositAmount;
         count =+1;
            addTransaction(new Transactions("00DEP"+ count, "DEPOSIT", depositAmount,
            LocalDateTime.now(),"Deposit",getBalance()));
    }

    public abstract void withdraw(double withdrawAmount);
    
    public void addTransaction(Transactions t){
        if (transactions == null) {
            transactions = new ArrayList<>();
        }
        transactions.add(t);
    }

    public ArrayList<Transactions> getTransactionHistory(){
        return transactions;
    }

    public String getAccuntDetails(){
        return "Account Number: " + accountNumber +
                "\nAccount Holder: "+ accountHolderName+
                "\nBalance: " + balance +
                "\nDate Opened: " + dateOpened+
                "\nAccount Status: " + accountStatus;
    }

    public boolean isActive(){
        if(accountStatus.equalsIgnoreCase("ACTIVE")){
            status = true;
        }else {
            status = false;
        }
        return status;
    }

}
