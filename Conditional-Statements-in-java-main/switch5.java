//Q5.Java Program using switch to implement a mini ATM simulation
public class switch5 {
    public static void main(String[] args) {
        int choice = 2; // Example choice
        double balance = 1000.0;
        double amount;

        switch (choice) {
            case 1: // Check Balance
                System.out.println("Current Balance: $" + balance);
                break;
            case 2: // Deposit Money
                amount = 200.0; // Example deposit amount
                balance += amount;
                System.out.println("Deposited: $" + amount);
                System.out.println("New Balance: $" + balance);
                break;
            case 3: // Withdraw Money
                amount = 150.0; // Example withdrawal amount
                if (amount <= balance) {
                    balance -= amount;
                    System.out.println("Withdrew: $" + amount);
                    System.out.println("New Balance: $" + balance);
                } else {
                    System.out.println("Error: Insufficient funds");
                }
                break;
            default:
                System.out.println("Invalid choice");
                break;
        }
    }
}