class Bank {
    int balance = 1000;

    synchronized void withdraw(String user, int amt) {
        if (balance >= amt) {
            balance -= amt;
            System.out.println(user + " withdrew " + amt + ", Balance: " + balance);
        } else {
            System.out.println(user + " - Not enough balance!");
        }
    }
}

public class Main{
    public static void main(String[] args) {
        Bank b = new Bank();

        new Thread(() -> b.withdraw("User1", 700)).start();
        new Thread(() -> b.withdraw("User2", 500)).start();
    }
}
