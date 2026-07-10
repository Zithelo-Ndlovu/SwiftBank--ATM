package gui;
import javax.swing.*;
import model.Account;
import model.CurrentAccount;
import app.Main;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ATMFrame extends JFrame implements ActionListener{
    private Account currentAccount;
    private ArrayList<Account> accounts;
    private JLabel balanceLabel = new JLabel();
    private JTextField amountField = new JTextField();
    private JButton depositButton = new JButton("DEPOSIT");
    private JButton withdrawButton =  new JButton("WITHDRAW");
    private JButton viewHistoryButton = new JButton("VIEW TRANSACTION HISTORY");
    private JButton logoutButton = new JButton("LOGOUT");
    private JPanel centerPanel = new JPanel();
    private String bal; 
    private double amount;
    private JPanel buttonPanel = new JPanel(new FlowLayout());
   
    public ATMFrame(Account currAccount, ArrayList<Account> accounts) {
        this.currentAccount = currAccount;
        this.accounts = accounts;

        this.setSize(500, 400);
        this.setTitle("ATM");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(new BorderLayout());

        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(amountField, BorderLayout.NORTH);
        buttonPanel.add(depositButton);
        buttonPanel.add(withdrawButton);
        buttonPanel.add(viewHistoryButton);
        centerPanel.add(buttonPanel, BorderLayout.CENTER);
        centerPanel.setVisible(true);
        add(balanceLabel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(logoutButton, BorderLayout.SOUTH); 
       
        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        viewHistoryButton.addActionListener(this);
        logoutButton.addActionListener(this);

        this.addWindowFocusListener(new WindowFocusListener() {
    @Override
    public void windowGainedFocus(WindowEvent e) {
        displayBalance();
    }

    @Override
    public void windowLostFocus(WindowEvent e) {
        
    }});
        this.setVisible(true);

    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == depositButton){
            deposit();
        } else if(e.getSource() == withdrawButton){
            withdraw();
        } else if(e.getSource() == viewHistoryButton){
            openHistory();
        }else if(e.getSource() == logoutButton){
            logout();
        }
    }

    public void deposit(){
        if ( amountField.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Please Enter An Amount.");
            return;
        }
        try {
            amount = Double.parseDouble(amountField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please Enter A Valid Amount.");
            return;
        }
        if (amount <= 0) {
            JOptionPane.showMessageDialog(this, "Amount Must Be Greater Than Zero.");
            return;
        }
        currentAccount.deposit(amount);
        displayBalance();
        Main.saveAccounts();
        amountField.setText("");
    }

    public void withdraw(){
        if ( amountField.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Please Enter An Amount.");
            return;
        }
        try {
            amount = Double.parseDouble(amountField.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please Enter A Valid Amount.");
            return;
        }
        if (amount <= 0) {
            JOptionPane.showMessageDialog(this, "Amount Must Be Greater Than Zero.");
            return;
        }
        currentAccount.withdraw(amount);
        displayBalance();
        Main.saveAccounts();
        amountField.setText("");
        if (currentAccount instanceof CurrentAccount) {
            if (((CurrentAccount) currentAccount).isOverDrawn()) {
                JOptionPane.showMessageDialog(this, "Warning: Your Account Is Overdrawn. Please Deposit Funds.");
            }
        }
    }

    public void openHistory(){
        new TransactionHistoryFrame(currentAccount, accounts);
        this.dispose();
    }

    public void logout(){
        new LoginFrame(accounts);
        this.dispose();
    }

    public void displayBalance(){
        bal = "" + currentAccount.getBalance();
        balanceLabel.setText("Current Balance: R " + bal);
    }

}
