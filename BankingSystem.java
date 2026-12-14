import java.util.Scanner;

public class BankingSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static BankAccount account;

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("       JAVA BANKING SYSTEM");
        System.out.println("================================");

        createAccount();

        int choice;
        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    depositMoney();
                    break;
                case 2:
                    withdrawMoney();
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    showTransactions();
                    break;
                case 5:
                    showAccountDetails();
                    break;
                case 0:
                    System.out.println("Thank you for using Java Banking System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void createAccount() {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter name: ");
            name = scanner.nextLine().trim();
        }

        System.out.print("Enter account number: ");
        String number = scanner.nextLine().trim();
        while (number.isEmpty()) {
            System.out.print("Account number cannot be empty. Enter number: ");
            number = scanner.nextLine().trim();
        }

        double openingBalance = readDouble("Enter opening balance (Rs.): ");
        while (openingBalance < 0) {
            System.out.println("Opening balance cannot be negative.");
            openingBalance = readDouble("Enter opening balance (Rs.): ");
        }

        account = new BankAccount(number, name, openingBalance);
        System.out.println("Account created successfully!");
    }

    private static void showMenu() {
        System.out.println("\n----------- MAIN MENU -----------");
        System.out.println("1. Deposit Money");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Check Balance");
        System.out.println("4. Transaction History");
        System.out.println("5. Account Details");
        System.out.println("0. Exit");
        System.out.println("---------------------------------");
    }

    private static void depositMoney() {
        double amount = readDouble("Enter deposit amount (Rs.): ");
        if (account.deposit(amount)) {
            System.out.println("Deposit successful.");
            checkBalance();
        } else {
            System.out.println("Amount must be greater than zero.");
        }
    }

    private static void withdrawMoney() {
        double amount = readDouble("Enter withdrawal amount (Rs.): ");
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful.");
            checkBalance();
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    private static void checkBalance() {
        System.out.printf("Available balance: Rs. %.2f%n", account.getBalance());
    }

    private static void showTransactions() {
        System.out.println("\n------- TRANSACTION HISTORY -------");
        for (String transaction : account.getTransactions()) {
            System.out.println(transaction);
        }
    }

    private static void showAccountDetails() {
        System.out.println("\n---------- ACCOUNT DETAILS --------");
        System.out.println("Account holder: " + account.getAccountHolder());
        System.out.println("Account number: " + account.getAccountNumber());
        checkBalance();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value)) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Show the validation message below.
            }
            System.out.println("Please enter a valid amount.");
        }
    }
}
