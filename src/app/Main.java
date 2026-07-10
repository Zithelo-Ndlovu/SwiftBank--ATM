package app;

import model.Account;
import model.SavingsAccount;
import model.CurrentAccount;
import model.DataManager;
import model.PasswordManager;
import gui.LoginFrame;
import java.util.ArrayList;
import java.time.LocalDate;

public class Main {
    private static ArrayList<Account> accounts;
    private static DataManager dataManager;
    public static void main(String[] args) {
        dataManager = new DataManager("accounts.json");
        accounts = dataManager.loadAccounts();
        if (accounts.isEmpty()) {
            seedData();
            dataManager.saveAccounts(accounts);
        }
        new LoginFrame(accounts);
    }

    private static void seedData() {
         PasswordManager pm = new PasswordManager();

        // Savings Accounts
        SavingsAccount s1 = new SavingsAccount(
            "ACC001", "John Doe", 5000.00, LocalDate.now(),
            "ACTIVE", pm.hashPassword("password123"),
            0.035, 1000.00, 3, 0
        );

        s1.setPasswordHash(pm.hashPassword("password123"));

        SavingsAccount s2 = new SavingsAccount(
            "ACC002", "Jane Smith", 12000.00, LocalDate.now(),
            "ACTIVE", pm.hashPassword("jane456"),
            0.045, 500.00, 5, 0
        );

        s2.setPasswordHash(pm.hashPassword("jane456"));

        SavingsAccount s3 = new SavingsAccount(
            "ACC003", "Sipho Ndlovu", 8500.00, LocalDate.now(),
            "ACTIVE", pm.hashPassword("sipho789"),
            0.035, 1000.00, 3, 0
        );

        s3.setPasswordHash(pm.hashPassword("sipho789"));

        CurrentAccount c1 = new CurrentAccount(
            "ACC004", "Thabo Mokoena", 15000.00, LocalDate.now(),
            "ACTIVE", pm.hashPassword("thabo321"),
            2000.00, 50.00);

        c1.setPasswordHash(pm.hashPassword("thabo321"));

        CurrentAccount c2 = new CurrentAccount(
            "ACC005", "Ayanda Dlamini", 9000.00, LocalDate.now(),
            "ACTIVE", pm.hashPassword("ayanda654"),
            1500.00, 75.00);

        c2.setPasswordHash(pm.hashPassword("ayanda654"));

        accounts.add(s1);
        accounts.add(s2);
        accounts.add(s3);
        accounts.add(c1);
        accounts.add(c2);
    }

    public static Account findAccount(String accountNumber) {
    for (Account account : accounts) {
        if (account.getAccountNumber().equals(accountNumber)) {
            return account;
        }
    }
        return null;
    }

    public static void saveAccounts() {
        dataManager.saveAccounts(accounts);
    }
}
