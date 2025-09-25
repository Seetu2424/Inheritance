import java.util.Scanner;

class Account {
    private String accNo;
    private String name;
    private double balance;

    // Constructor
    Account(String accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    // Getters
    public String getAccNo() { return accNo; }
    public String getName() { return name; }
    public double getBalance() { return balance; }

    // Setters
    public void setName(String newName) { this.name = newName; }

    // Deposit
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Not enough balance!");
        }
    }

    // Show details
    public void showDetails() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = null; // initially no account

        while (true) {
            System.out.println("\n=== BANK MENU ===");
            System.out.println("1. Create Account");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Modify Account (Change Name)");
            System.out.println("6. Delete Account");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    if (acc == null) {
                        System.out.print("Enter Account No: ");
                        String no = sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Initial Balance: ");
                        double bal = sc.nextDouble();
                        acc = new Account(no, name, bal);
                        System.out.println("Account Created!");
                    } else {
                        System.out.println("Account already exists!");
                    }
                    break;

                case 2:
                    if (acc != null) {
                        System.out.println("Balance: " + acc.getBalance());
                    } else {
                        System.out.println("No account found!");
                    }
                    break;

                case 3:
                    if (acc != null) {
                        System.out.print("Enter amount to deposit: ");
                        double d = sc.nextDouble();
                        acc.deposit(d);
                    } else {
                        System.out.println("No account found!");
                    }
                    break;

                case 4:
                    if (acc != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double w = sc.nextDouble();
                        acc.withdraw(w);
                    } else {
                        System.out.println("No account found!");
                    }
                    break;

                case 5:
                    if (acc != null) {
                        System.out.print("Enter new name: ");
                        String newName = sc.nextLine();
                        acc.setName(newName);
                        System.out.println("Name updated!");
                    } else {
                        System.out.println("No account found!");
                    }
                    break;

                case 6:
                    if (acc != null) {
                        acc = null;
                        System.out.println("Account deleted!");
                    } else {
                        System.out.println("No account found!");
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}