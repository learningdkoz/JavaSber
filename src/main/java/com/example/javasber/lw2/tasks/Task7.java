package com.example.javasber.lw2.tasks;

public class Task7 {

    interface BankAccountOperations {
        void deposit(double amount);
        void withdraw(double amount);
        double getBalance();
    }

    static class BankAccount implements BankAccountOperations {
        private final String owner;
        private double balance;

        BankAccount(String owner, double initialBalance) {
            this.owner = owner;
            this.balance = initialBalance;
        }

        @Override
        public void deposit(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Сумма должна быть положительной");
            balance += amount;
            System.out.printf("Пополнение на %.2f. Баланс: %.2f%n", amount, balance);
        }

        @Override
        public void withdraw(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Сумма должна быть положительной");
            if (amount > balance) {
                System.out.println("Недостаточно средств");
                return;
            }
            balance -= amount;
            System.out.printf("Снятие %.2f. Баланс: %.2f%n", amount, balance);
        }

        @Override
        public double getBalance() { return balance; }

        @Override
        public String toString() {
            return "BankAccount{owner='" + owner + "', balance=" + balance + "}";
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Иван Иванов", 1000.0);
        System.out.println(account);

        account.deposit(500.0);
        account.withdraw(200.0);
        account.withdraw(2000.0);

        System.out.printf("Итоговый баланс: %.2f%n", account.getBalance());
    }
}
