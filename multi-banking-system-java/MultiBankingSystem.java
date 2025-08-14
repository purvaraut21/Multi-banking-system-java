import java.util.*;

class Account {
    private String accountHolder;
    private String accountNumber;
    private double balance;

    public Account(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("₹" + amount + " deposited successfully.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        if (amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void displayAccount() {
        System.out.println("Account Holder: " + accountHolder + ", Account No: " + accountNumber + ", Balance: ₹" + balance);
    }
}

class Bank {
    private String bankName;
    private List<Account> accounts = new ArrayList<>();

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public String getBankName() {
        return bankName;
    }

    public void createAccount(String holder, String accNo, double initialDeposit) {
        // Check duplicate
        if (findAccount(accNo) != null) {
            System.out.println("Account number already exists in " + bankName);
            return;
        }
        if (initialDeposit < 0) {
            System.out.println("Initial deposit cannot be negative.");
            return;
        }
        accounts.add(new Account(holder, accNo, initialDeposit));
        System.out.println("Account created successfully in " + bankName);
    }

    public Account findAccount(String accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNo)) return acc;
        }
        return null;
    }

    public void displayAllAccounts() {
        System.out.println("--- Accounts in " + bankName + " ---");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for (Account acc : accounts) {
            acc.displayAccount();
        }
    }
}

public class MultiBankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Bank> banks = new HashMap<>();

        // Pre-added banks
        banks.put("SBI", new Bank("SBI"));
        banks.put("HDFC", new Bank("HDFC"));
        banks.put("ICICI", new Bank("ICICI"));

        while (true) {
            System.out.println("\n--- Multi Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts in a Bank");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = -1;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1: {
                    System.out.print("Enter Bank Name (SBI/HDFC/ICICI): ");
                    String bankName = sc.nextLine().trim().toUpperCase();
                    Bank bank = banks.get(bankName);
                    if (bank == null) {
                        System.out.println("Bank not found!");
                        break;
                    }
                    System.out.print("Enter Account Holder Name: ");
                    String holder = sc.nextLine().trim();
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine().trim();
                    System.out.print("Enter Initial Deposit: ");
                    double initDeposit;
                    try {
                        initDeposit = Double.parseDouble(sc.nextLine().trim());
                    } catch (Exception e) {
                        System.out.println("Invalid amount.");
                        break;
                    }
                    bank.createAccount(holder, accNo, initDeposit);
                    break;
                }
                case 2: {
                    System.out.print("Enter Bank Name: ");
                    String bankName = sc.nextLine().trim().toUpperCase();
                    Bank bank = banks.get(bankName);
                    if (bank == null) {
                        System.out.println("Bank not found!");
                        break;
                    }
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine().trim();
                    Account account = bank.findAccount(accNo);
                    if (account != null) {
                        System.out.print("Enter Deposit Amount: ");
                        double amount;
                        try {
                            amount = Double.parseDouble(sc.nextLine().trim());
                        } catch (Exception e) {
                            System.out.println("Invalid amount.");
                            break;
                        }
                        account.deposit(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter Bank Name: ");
                    String bankName = sc.nextLine().trim().toUpperCase();
                    Bank bank = banks.get(bankName);
                    if (bank == null) {
                        System.out.println("Bank not found!");
                        break;
                    }
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine().trim();
                    Account account = bank.findAccount(accNo);
                    if (account != null) {
                        System.out.print("Enter Withdraw Amount: ");
                        double amount;
                        try {
                            amount = Double.parseDouble(sc.nextLine().trim());
                        } catch (Exception e) {
                            System.out.println("Invalid amount.");
                            break;
                        }
                        account.withdraw(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                }
                case 4: {
                    System.out.print("Enter Bank Name: ");
                    String bankName = sc.nextLine().trim().toUpperCase();
                    Bank bank = banks.get(bankName);
                    if (bank == null) {
                        System.out.println("Bank not found!");
                        break;
                    }
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine().trim();
                    Account account = bank.findAccount(accNo);
                    if (account != null) {
                        account.displayAccount();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                }
                case 5: {
                    System.out.print("Enter Bank Name: ");
                    String bankName = sc.nextLine().trim().toUpperCase();
                    Bank bank = banks.get(bankName);
                    if (bank != null) {
                        bank.displayAllAccounts();
                    } else {
                        System.out.println("Bank not found!");
                    }
                    break;
                }
                case 6:
                    System.out.println("Thank you for using Multi Banking System!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
