package model;

import java.time.LocalDateTime;

public class Transactions {
    private String transactionId;
    private String transactionType;
    private double amount;
    private LocalDateTime dateTime;
    private String description;
    private double balanceAfter;
    
    public Transactions(String transactionId, String transactionType, double amount, LocalDateTime dateTime,
            String description, double balanceAfter) {
        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.dateTime = dateTime;
        this.description = description;
        this.balanceAfter = balanceAfter;
    }
    /*GETTERS */
        public String getTransactionId() {
            return transactionId;
        }

        public String getTransactionType() {
            return transactionType;
        }

        public double getAmount() {
            return amount;
        }

        public LocalDateTime getDateTime() {
            return dateTime;
        }

        public String getDescription() {
            return description;
        }

        public double getBalanceAfter() {
            return balanceAfter;
        }

    /*SETTERS */
        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }
        public void setTransactionType(String transactionType) {
            this.transactionType = transactionType;
        }
        public void setAmount(double amount) {
            this.amount = amount;
        }
        public void setDateTime(LocalDateTime dateTime) {
            this.dateTime = dateTime;
        }
        public void setDescription(String description) {
            this.description = description;
        }
        public void setBalanceAfter(double balanceAfter) {
            this.balanceAfter = balanceAfter;
        }

     @Override
    public String toString() {
        return "Transactions: " + transactionId + 
        "\nTransaction Type: " + transactionType + 
        "\nAmount: " + amount + 
        "\nDate: " + dateTime + 
        "\nDescription: " + description + 
        "\nBalance After: " + balanceAfter;
    }
}
