package gui;

import javax.swing.*;
import model.Account;
import model.CurrentAccount;

import java.awt.*;
import java.awt.event.*;
import model.PasswordManager;
import model.SavingsAccount;

import java.util.ArrayList;

public class LoginFrame extends JFrame implements ActionListener{
    private ArrayList<Account> accounts;
    private PasswordManager pass = new PasswordManager();
    private JTextField accountNumberField = new JTextField();
    private JLabel nameLabel= new JLabel("Account Number: ");
    private JTextField passwordField = new JTextField();
    private JLabel passwordLabel = new JLabel("Password: ");
    private JButton loginButton = new JButton("LOGIN");
    private JLabel errorLabel = new JLabel();
    private JLabel lab = new JLabel("");
    private boolean valid;
    private String username;
    private String password;
    private Account loggedAccount;
     
    public LoginFrame(ArrayList<Account> accounts) {
        this.accounts = accounts; 
        this.setTitle("BANK LOGIN");
        this.setSize(400,300);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(new GridLayout(4,2));
        this.add(nameLabel);
        this.add(accountNumberField);
        this.add(passwordLabel);
        this.add(passwordField);
        this.add(errorLabel);
        this.add(lab);
        this.add(loginButton);
        this.setVisible(true);
        loginButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == loginButton){
            validateCredentilas(username, password);
            if(valid && loggedAccount != null){
                if(loggedAccount instanceof SavingsAccount) {
                    ((SavingsAccount) loggedAccount).applyInterest();
                    ((SavingsAccount) loggedAccount).resetWithdrawalCount();
                }else if(loggedAccount instanceof CurrentAccount) {
                    ((CurrentAccount) loggedAccount).deductMonthlyFee();
                }
                openATM(loggedAccount);
            }else{
                clearFields();
            }
        }
    }

    public void validateCredentilas(String username, String password){
        username = accountNumberField.getText().trim();
        password = passwordField.getText().trim();
        for (Account account : accounts) {
            if(account.getAccountNumber().equals(username) && pass.checkPassword(password, account.getPasswordHash())){
                this.loggedAccount = account;
                valid = true;
                break;
            } 
        } 
    }

    public void openATM(Account account){
        new ATMFrame(account, accounts);
        this.dispose();
    }

    public void clearFields(){
        errorLabel.setBackground(Color.RED);
        errorLabel.setText("Incorrect Login Details");
        accountNumberField.setText("");
        passwordField.setText("");
    }
    
     
}
