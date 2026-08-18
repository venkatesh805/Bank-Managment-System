class Bank {
    // Instance Variables
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    // Parameterized Constructor
    public Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    // Method 1: Display Bank Details
    public void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }

    // Method 2: Display User Details
    public void displayUserDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
    }

    // Method 3: Display Account Details
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

    // Method 4: Create Account Summary
    public String createAccountSummary() {
        String accountSummary = "Bank Name: " + bankName +
                ", User Name: " + userName +
                ", Account Number: " + accountNumber +
                ", Account Type: " + accountType +
                ", Balance: " + balance;
        return accountSummary;
    }

    // Method 5: Check Minimum Balance
    public boolean hasMinimumBalance(double minimumBalance) {
        boolean result = balance >= minimumBalance;
        return result;
    }
}

class Main {
    public static void main(String[] args) {
        // Create a Bank object using the parameterized constructor
        Bank myAccount = new Bank("State Bank", 101, "Alex Morgan", 9876543210L, "Savings", 5000.0);

        // Call display methods
        System.out.println("--- Bank Details ---");
        myAccount.displayBankDetails();

        System.out.println("\n--- User Details ---");
        myAccount.displayUserDetails();

        System.out.println("\n--- Account Details ---");
        myAccount.displayAccountDetails();

        // Call method returning account summary
        System.out.println("\n--- Account Summary ---");
        String summary = myAccount.createAccountSummary();
        System.out.println(summary);

        // Check minimum balance condition
        System.out.println("\n--- Minimum Balance Check ---");
        double minRequired = 1000.0;
        boolean maintainsMinBalance = myAccount.hasMinimumBalance(minRequired);
        System.out.println("Has minimum balance of " + minRequired + "? " + maintainsMinBalance);
    }
}