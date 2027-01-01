public class MobileDemo {
    public static void main(String[] args) {
        MobilePlan plan = new MobilePlan();
        plan.recharge(50);
        plan.call(20);
        plan.call(40); // refused, only 30 left
        System.out.println("Balance: " + plan.getBalance());
    }
}

class MobilePlan {
    private int balance = 0;

    void recharge(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Recharged " + amount);
        }
    }

    void call(int minutes) {
        if (minutes <= 0) {
            System.out.println("Minutes must be more than 0");
        } else if (minutes > balance) { // 1 rupee a minute
            System.out.println("Balance too low for " + minutes + " minutes");
        } else {
            balance -= minutes;
            System.out.println("Called for " + minutes + " minutes");
        }
    }

    int getBalance() {
        return balance;
    }
}
