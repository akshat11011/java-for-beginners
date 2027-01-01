public class BankDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Meera");
        account.deposit(1000);
        account.withdraw(300);
        account.withdraw(5000); // refused
        System.out.println("Balance: " + account.getBalance());
    }
}

class BankAccount {
    private String owner;
    private int balance = 0; // only this class can change it

    BankAccount(String owner) {
        this.owner = owner;
    }

    void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be more than 0");
            return;
        }
        balance += amount;
        System.out.println(owner + " deposited " + amount);
    }

    void withdraw(int amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Cannot withdraw " + amount);
            return;
        }
        balance -= amount;
        System.out.println(owner + " withdrew " + amount);
    }

    int getBalance() {
        return balance;
    }
}
