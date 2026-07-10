package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class SavingsAccount extends Account {

    private double interestRate;
    private double minimumBalance;
    private int withdrawalLimit;
    private int withdrawalCount;
    private double interest;
    private int intCount;
    private LocalDate lastInterestDate;
    private LocalDate lastResetDate;
    
    public SavingsAccount(String accountNumber, String accountHolderName, double balance, LocalDate dateOpened,
            String accountStatus, String passwordHash, double interestRate, double minimumBalance, int withdrawalLimit,
            int withdrawalCount) {
        super(accountNumber, accountHolderName, balance, dateOpened, accountStatus, passwordHash, "savings");
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
        this.withdrawalLimit = withdrawalLimit;
        this.withdrawalCount = withdrawalCount;
    }

    /*GETTERS */
        public double getInterestRate() {
            return interestRate;
        }
        public double getMinimumBalance() {
            return minimumBalance;
        }
        public int getWithdrawalLimit() {
            return withdrawalLimit;
        }
        public int getWithdrawalCount() {
            return withdrawalCount;
        }

    /*SETTERS */    
        public void setInterestRate(double interestRate) {
            this.interestRate = interestRate;
        }

        public void setMinimumBalance(double minimumBalance) {
            this.minimumBalance = minimumBalance;
        }

        public void setWithdrawalLimit(int withdrawalLimit) {
            this.withdrawalLimit = withdrawalLimit;
        }

        public void setWithdrawalCount(int withdrawalCount) {
            this.withdrawalCount = withdrawalCount;
        }

    @Override
    public void withdraw(double withdrawAmount) {
        double balanceAfter = getBalance() - withdrawAmount;
        if( balanceAfter > minimumBalance && withdrawalCount < withdrawalLimit){
            setBalance(balanceAfter);
            withdrawalCount =+ 1;
            setCount(getCount() + 1);
            addTransaction(new Transactions("00SAW"+ getCount(), "WITHDRAWAL", withdrawAmount,
            LocalDateTime.now(),"Savings Withdrawal",getBalance()));
        }else if(withdrawalCount == withdrawalLimit) {
           System.out.println("Withdrawal denied - minimum balance or limit reached");
        }
    }

    public void applyInterest(){
        if (lastInterestDate == null || LocalDate.now().getMonth() != lastInterestDate.getMonth()){
            interest = getBalance() * interestRate;
            setBalance(getBalance() + interest);
            intCount++;
            addTransaction(new Transactions( "INT00"+ intCount, "INTEREST EARNED ", interest, LocalDateTime.now(),
            "Monthly interest applied", getBalance()));
            lastInterestDate = LocalDate.now();
        }
    }   

    public void resetWithdrawalCount(){
        if (lastResetDate == null || LocalDate.now().getMonth() != lastResetDate.getMonth()){
            setWithdrawalCount(0);
            lastResetDate = LocalDate.now();
        }
    }

    @Override
    public String getAccuntDetails() {
        return super.getAccuntDetails() +
            "\nInterest Rate: " + interestRate +
            "\nWithdrawal Limit: " + withdrawalLimit;
    }

}
