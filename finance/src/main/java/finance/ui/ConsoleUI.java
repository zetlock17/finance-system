package finance.ui;

import finance.exception.FinanceException;
import finance.exception.ValidationException;
import finance.model.Account;
import finance.model.Operation;
import finance.service.WalletService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final WalletService walletService;
    private final Scanner scanner;

    public ConsoleUI(WalletService walletService) {
        this.walletService = walletService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1":
                        createAccount();
                        break;
                    case "2":
                        listAccounts();
                        break;
                    case "3":
                        deleteAccount();
                        break;
                    case "4":
                        addIncome();
                        break;
                    case "5":
                        addExpense();
                        break;
                    case "6":
                        transfer();
                        break;
                    case "7":
                        showHistory();
                        break;
                    case "0":
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (FinanceException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (ValidationException e) {
                System.out.println("Validation Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Personal Finance Manager ---");
        System.out.println("1. Create Account");
        System.out.println("2. List Accounts");
        System.out.println("3. Delete Account");
        System.out.println("4. Add Income");
        System.out.println("5. Add Expense");
        System.out.println("6. Transfer");
        System.out.println("7. Show History");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private void createAccount() {
        System.out.print("Enter account name: ");
        String name = scanner.nextLine();
        System.out.print("Enter initial balance: ");
        BigDecimal balance = new BigDecimal(scanner.nextLine());
        Account account = walletService.createAccount(name, balance);
        System.out.println("Account created: " + account);
    }

    private void listAccounts() {
        List<Account> accounts = walletService.getAllAccounts();
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            accounts.forEach(System.out::println);
        }
    }

    private void deleteAccount() throws FinanceException {
        System.out.print("Enter account ID to delete: ");
        String id = scanner.nextLine();
        walletService.deleteAccount(id);
        System.out.println("Account deleted.");
    }

    private void addIncome() throws FinanceException {
        System.out.print("Enter account ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine());
        System.out.print("Enter category: ");
        String category = scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        walletService.addIncome(id, amount, category, description);
        System.out.println("Income added.");
    }

    private void addExpense() throws FinanceException {
        System.out.print("Enter account ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine());
        System.out.print("Enter category: ");
        String category = scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        walletService.addExpense(id, amount, category, description);
        System.out.println("Expense added.");
    }

    private void transfer() throws FinanceException {
        System.out.print("Enter source account ID: ");
        String fromId = scanner.nextLine();
        System.out.print("Enter destination account ID: ");
        String toId = scanner.nextLine();
        System.out.print("Enter amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine());
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        walletService.transfer(fromId, toId, amount, description);
        System.out.println("Transfer completed.");
    }

    private void showHistory() throws FinanceException {
        System.out.print("Enter account ID (or leave empty for all): ");
        String id = scanner.nextLine();
        List<Operation> operations;
        if (id.isEmpty()) {
            operations = walletService.getHistory();
        } else {
            operations = walletService.getHistory(id);
        }
        if (operations.isEmpty()) {
            System.out.println("No operations found.");
        } else {
            operations.forEach(System.out::println);
        }
    }
}
