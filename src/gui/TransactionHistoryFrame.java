package gui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Account;
import model.Transactions;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TransactionHistoryFrame extends JFrame implements ActionListener{
    private Account account;
    private ArrayList<Account> accounts;
    private String[] columns = {"Transaction ID", "Type", "Amount", "Balance After", "Date", "Description"};
    private DefaultTableModel table = new DefaultTableModel(columns, 0);
    private JTable transactionsTable = new JTable(table);
    private JScrollPane scrollPane = new JScrollPane(transactionsTable);
    private JButton backButton = new JButton("BACK");

    public TransactionHistoryFrame(Account account, ArrayList<Account> accounts) {
        this.accounts = accounts;
        this.account = account;
        this.setTitle("TRANSACTION HISTORY");
        this.setSize(600, 400);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        backButton.addActionListener(this);
        add(backButton, BorderLayout.SOUTH);
        loadTransactions();
        this.setVisible(true);

    }

    public void loadTransactions() {
         table.setRowCount(0);
    if (account.getTransactionHistory() == null) return;
    System.out.println("Transaction count: " +account.getTransactionHistory().size());
    for (Transactions t : account.getTransactionHistory()) {
        table.addRow(new Object[]{
            t.getTransactionId(),
            t.getTransactionType(),
            t.getAmount(),
            t.getBalanceAfter(),
            t.getDateTime(),
            t.getDescription()
        });
    }
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == backButton){
            backToATM();
        }
    }
    
    public void backToATM(){
        new ATMFrame(account, accounts);
        this.dispose();
    }

}
