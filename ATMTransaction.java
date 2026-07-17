import java.util.*;

/**
 * ATM Transaction Simulation
 * ---------------------------
 * Demonstrates a common ATM flow where, instead of asking only for a PIN,
 * the user is given a choice of authentication methods:
 *   1. Fingerprint
 *   2. Face Recognition
 *   3. Secret PIN
 *   4. Mobile Number OTP
 *
 * Since real biometric hardware / SMS gateways aren't available in a plain
 * Java console app, fingerprint and face recognition are SIMULATED
 * (they just prompt the user to confirm a scan). PIN and OTP are handled
 * with real input validation.
 */
public class ATMTransaction {

    // ---- Dummy account data (in a real system this comes from a database) ----
    private static final String ACCOUNT_HOLDER = "Saanketh";
    private static final String CORRECT_PIN = "1234";
    private static final String MOBILE_NUMBER = "98XXXXXX10"; // masked for display
    private static double balance = 25000.00;

    private static final Scanner sc = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {
        printBanner();

        boolean authenticated = false;
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;

        while (!authenticated && attempts < MAX_ATTEMPTS) {
            authenticated = showAuthMenu();
            if (!authenticated) {
                attempts++;
                System.out.println("\n❌ Authentication failed. Attempts left: " + (MAX_ATTEMPTS - attempts));
            }
        }

        if (!authenticated) {
            System.out.println("\n🚫 Too many failed attempts. Card blocked. Please contact your bank.");
            return;
        }

        System.out.println("\n✅ Authentication successful. Welcome, " + ACCOUNT_HOLDER + "!");
        showTransactionMenu();

        System.out.println("\nThank you for using the ATM. Have a nice day!");
    }

    private static void printBanner() {
        System.out.println("=========================================");
        System.out.println("        WELCOME TO JAVA BANK ATM        ");
        System.out.println("=========================================");
    }

    /**
     * Displays the authentication method menu and routes to the
     * corresponding verification method. Returns true if verified.
     */
    private static boolean showAuthMenu() {
        System.out.println("\nSelect an authentication method to proceed:");
        System.out.println("  1. Fingerprint");
        System.out.println("  2. Face Recognition");
        System.out.println("  3. Secret PIN");
        System.out.println("  4. Mobile Number OTP");
        System.out.print("Enter your choice (1-4): ");

        String choice = sc.next().trim();

        switch (choice) {
            case "1":
                return verifyFingerprint();
            case "2":
                return verifyFaceRecognition();
            case "3":
                return verifyPin();
            case "4":
                return verifyOtp();
            default:
                System.out.println("Invalid choice. Please select a valid option.");
                return false;
        }
    }

    // ---------------- Authentication Methods ----------------

    private static boolean verifyFingerprint() {
        System.out.println("\n👆 Place your finger on the scanner...");
        simulateDelay();
        System.out.print("Simulated scan complete. Was the fingerprint a match? (y/n): ");
        String response = sc.next().trim().toLowerCase();
        return response.equals("y");
    }

    private static boolean verifyFaceRecognition() {
        System.out.println("\n🙂 Look directly into the camera...");
        simulateDelay();
        System.out.print("Simulated scan complete. Was the face a match? (y/n): ");
        String response = sc.next().trim().toLowerCase();
        return response.equals("y");
    }

    private static boolean verifyPin() {
        System.out.print("\n🔒 Enter your 4-digit secret PIN: ");
        String enteredPin = sc.next().trim();
        return enteredPin.equals(CORRECT_PIN);
    }

    private static boolean verifyOtp() {
        String otp = String.valueOf(1000 + random.nextInt(9000)); // 4-digit OTP
        System.out.println("\n📱 Sending OTP to registered mobile number " + MOBILE_NUMBER + "...");
        simulateDelay();
        // In a real system this would be sent via SMS gateway API instead of printed.
        System.out.println("(Simulated SMS) Your OTP is: " + otp);
        System.out.print("Enter the OTP you received: ");
        String enteredOtp = sc.next().trim();
        return enteredOtp.equals(otp);
    }

    private static void simulateDelay() {
        try {
            Thread.sleep(600);
        } catch (InterruptedException ignored) {
        }
    }

    // ---------------- Transaction Menu ----------------

    private static void showTransactionMenu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n----------- TRANSACTION MENU -----------");
            System.out.println("  1. Balance Inquiry");
            System.out.println("  2. Deposit Cash");
            System.out.println("  3. Withdraw Cash");
            System.out.println("  4. Mini Statement");
            System.out.println("  5. Exit");
            System.out.print("Enter your choice (1-5): ");
            String choice = sc.next().trim();

            switch (choice) {
                case "1":
                    System.out.printf("\n💰 Current Balance: ₹%.2f%n", balance);
                    break;
                case "2":
                    handleDeposit();
                    break;
                case "3":
                    handleWithdraw();
                    break;
                case "4":
                    printMiniStatement();
                    break;
                case "5":
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void handleDeposit() {
        System.out.print("\nEnter amount to deposit: ₹");
        double amount = readAmount();
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        balance += amount;
        System.out.printf("✅ Deposit successful. New balance: ₹%.2f%n", balance);
    }

    private static void handleWithdraw() {
        System.out.print("\nEnter amount to withdraw: ₹");
        double amount = readAmount();
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        if (amount > balance) {
            System.out.println("❌ Insufficient balance.");
            return;
        }
        if (amount % 100 != 0) {
            System.out.println("❌ Please enter an amount in multiples of 100.");
            return;
        }
        balance -= amount;
        System.out.printf("✅ Withdrawal successful. Please collect your cash. New balance: ₹%.2f%n", balance);
    }

    private static double readAmount() {
        try {
            return Double.parseDouble(sc.next().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void printMiniStatement() {
        System.out.println("\n------ MINI STATEMENT ------");
        System.out.println("Account Holder : " + ACCOUNT_HOLDER);
        System.out.printf("Current Balance: ₹%.2f%n", balance);
        System.out.println("(Detailed transaction history not available in this demo)");
    }
}
