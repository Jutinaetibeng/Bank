
package bankApp;

import java.util.Random;

public class Account {

    private double balance;
    private String name;
    private String pin;
    private String accountNumber;
    private String phoneNumber;

    public Account() {
        this.balance = 0;
    }

    public Account(String name, String pin, String phoneNumber) {
        this.balance = 0;
        this.name = name;
        this.pin = pin;
        this.phoneNumber = phoneNumber;

        Random random = new Random();
        this.accountNumber = String.valueOf(
                10000000000L + random.nextLong(90000000000L)
        );
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getPin() {
        return pin;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public void GeneratePin(String pin) {
        if (pin != null && pin.matches("\\d{4}")) {
            this.pin = pin;
        }
    }

    public CharSequence getAccountnumber() {
        return null;
    }
}
