package Java.Work.Java_College.Abstract;

abstract class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accNo, double balance) {
        this.accountNumber = accNo;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account " + accountNumber + " Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance in SavingsAccount!");
        }
    }
}

class CurrentAccount extends BankAccount {
    double overdraftLimit = 10000;

    CurrentAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}

public class Main4 {
    public static void main(String[] args) {
        BankAccount s = new SavingsAccount(101, 5000);
        BankAccount c = new CurrentAccount(102, 2000);

        s.deposit(2000);
        s.withdraw(6000);
        s.displayBalance();

        c.deposit(3000);
        c.withdraw(12000);
        c.displayBalance();
    }
}