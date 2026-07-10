package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CurrentAccount extends Account {

    private double overdraftLimit;
    private double monthlyFee;
    private boolean overDrawn;
    private double balanceAfter;
    private LocalDate deductDate;
    private int fee;

    public CurrentAccount(String accountNumber, String accountHolderName, double balance, LocalDate dateOpened,
            String accountStatus, String passwordHash, double overdraftLimit, double monthlyFee) {
        super(accountNumber, accountHolderName, balance, dateOpened, accountStatus, passwordHash, "current");
        this.overdraftLimit = overdraftLimit;
        this.monthlyFee = monthlyFee;
    }

    /*GETTERS */
        public double getOverdraftLimit() {
            return overdraftLimit;
        }

        public double getMonthlyFee() {
            return monthlyFee;
        }

    /*SETTERS */
        public void setOverdraftLimit(double overdraftLimit) {
            this.overdraftLimit = overdraftLimit;
        }

        public void setMonthlyFee(double monthlyFee) {
            this.monthlyFee = monthlyFee;
        }
        
     @Override
    public void withdraw(double withdrawAmount) {
        balanceAfter = getBalance() - withdrawAmount;
        if (balanceAfter >= -overdraftLimit){
            setBalance(balanceAfter);
            setCount(getCount() + 1);
            addTransaction(new Transactions("00CAW"+ getCount(), "WITHDRAWAL", withdrawAmount,
            LocalDateTime.now(),"Current Account Withdrawal",getBalance()));
        }else {
           System.out.println("Insufficient Funds - Exceeds Overdraft Limit.");
        }
    }

    public void deductMonthlyFee(){
        if (deductDate == null || LocalDate.now().getMonth() != deductDate.getMonth()){
            setBalance(getBalance()-monthlyFee);
            fee ++;
            addTransaction(new Transactions("FEE00"+ fee, "MONTHLY FEE ", monthlyFee,
            LocalDateTime.now(),"Monthly Fee Deduction.",getBalance()));
            deductDate = LocalDate.now();
        }
        
    }

     @Override
    public String getAccuntDetails() {
        return super.getAccuntDetails() +
            "\nOverdraft Limit: " + overdraftLimit +
            "\nMonthly Fee: " + monthlyFee;
    }

    public boolean isOverDrawn(){
        if(getBalance() < 0){
            overDrawn = true;
        } else{
            overDrawn = false;
        }
            return overDrawn;
    }

        
}
