package demo.java;
import java.util.Scanner;

public class BankManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // १. भाषा निवडणे
        System.out.println("Select your language / भाषा निवडा:");
        System.out.println("1. English");
        System.out.println("2. मराठी");
        System.out.print("Choose option (1 or 2): ");
        int langChoice = getValidInt(scanner, "Choose option (1 or 2): ", "कृपया फक्त नंबर टाका! / Please enter digits only: ");
        scanner.nextLine(); // Buffer clear

        boolean isEnglish = (langChoice == 1);

        // २. खाते तयार करणे
        System.out.println(isEnglish ? "\n=== Create Account ===" : "\n=== खाते तयार करा ===");
        
        // नावासाठी फक्त अक्षरे (Letters) व्हॅलिडेशन
        String name;
        while (true) {
            System.out.print(isEnglish ? "Enter your name: " : "तुमचे नाव टाका: ");
            name = scanner.nextLine();
            if (name.matches("[a-zA-Z\\s]+")) { // फक्त अक्षरे आणि स्पेस चालतील
                break;
            }
            System.out.println(isEnglish ? "Invalid! Name should contain letters only." : "चुकीचे! नावात फक्त अक्षरे पाहिजेत.");
        }

        // खाते क्रमांकासाठी फक्त नंबर व्हॅलिडेशन
        String accNum;
        while (true) {
            System.out.print(isEnglish ? "Enter account number: " : "नवीन खाते क्रमांक टाका: ");
            accNum = scanner.nextLine();
            if (accNum.matches("[0-9]+")) { // फक्त नंबर चालतील
                break;
            }
            System.out.println(isEnglish ? "Invalid! Account number should contain digits only." : "चुकीचे! खाते क्रमांकात फक्त नंबर पाहिजेत.");
        }
        
        // सुरवातीची रक्कम (फक्त नंबर)
        System.out.print(isEnglish ? "Enter Initial Deposit: " : "सुरवातीला जमा करायची रक्कम: ");
        double initialDeposit = getValidDouble(scanner, isEnglish ? "Enter Initial Deposit: " : "सुरवातीला जमा करायची रक्कम: ", isEnglish ? "Invalid! Enter amount in numbers only: " : "चुकीचे! रक्कम फक्त नंबरमध्ये टाका: ");
        
        // पिन सेट करणे (फक्त ४ अंकी नंबर)
        int setPin;
        while (true) {
            System.out.print(isEnglish ? "Set your 4-digit secret PIN: " : "तुमचा ४-अंकी गुपित पिन सेट करा: ");
            setPin = getValidInt(scanner, "", "");
            if (String.valueOf(setPin).length() == 4) {
                break;
            }
            System.out.println(isEnglish ? "PIN must be exactly 4 digits!" : "पिन बरोबर ४ अंकांचाच असावा!");
        }

        // Object creation
        Account userAccount = new Account(accNum, name, initialDeposit, setPin);
        System.out.println(isEnglish ? "\nAccount created successfully!" : "\nखाते यशस्वीरीत्या तयार झाले!");

        int choice;
        do {
            // मेनू दाखवणे
            if (isEnglish) {
                System.out.println("\n--- MENU ---");
                System.out.println("1. View Account Info");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Exit");
                System.out.print("Choose option (1-4): ");
            } else {
                System.out.println("\n--- मेनू ---");
                System.out.println("१. खात्याची माहिती पहा");
                System.out.println("२. पैसे जमा करा (Deposit)");
                System.out.println("३. पैसे काढा (Withdraw)");
                System.out.println("४. बाहेर पडा (Exit)");
                System.out.print("तुमचा पर्याय निवडा (१-४): ");
            }
            
            choice = getValidInt(scanner, "", isEnglish ? "Please enter digits 1-4: " : "कृपया फक्त १ ते ४ मधील नंबर टाका: ");

            switch (choice) {
                case 1:
                    System.out.print(isEnglish ? "Enter your PIN: " : "तुमचा पिन टाका: ");
                    int p1 = getValidInt(scanner, "", "");
                    if (userAccount.checkPin(p1)) {
                        userAccount.displayAccountInfo();
                    } else {
                        System.out.println(isEnglish ? "Wrong PIN! Access Denied." : "चुकीचा पिन! परवानगी नाकारली.");
                    }
                    break;

                case 2:
                    System.out.print(isEnglish ? "Enter deposit amount: ₹" : "जमा करायची रक्कम टाका: ₹");
                    double depAmount = getValidDouble(scanner, "", isEnglish ? "Invalid amount: " : "चुकीची रक्कम: ");
                    userAccount.deposit(depAmount);
                    break;

                case 3:
                    System.out.print(isEnglish ? "Enter your PIN: " : "तुमचा पिन टाका: ");
                    int p2 = getValidInt(scanner, "", "");
                    if (userAccount.checkPin(p2)) {
                        System.out.print(isEnglish ? "Enter withdraw amount: ₹" : "काढायची रक्कम टाका: ₹");
                        double witAmount = getValidDouble(scanner, "", isEnglish ? "Invalid amount: " : "चुकीची रक्कम: ");
                        userAccount.withdraw(witAmount);
                    } else {
                        System.out.println(isEnglish ? "Wrong PIN! Transaction Failed." : "चुकीचा पिन! व्यवहार रद्द झाला.");
                    }
                    break;

                case 4:
                    System.out.println(isEnglish ? "Thank you for using the bank!" : "बँक वापरल्याबद्दल धन्यवाद!");
                    break;

                default:
                    System.out.println(isEnglish ? "Invalid choice! Enter 1 to 4." : "चुकीचा पर्याय! १ ते ४ मधील नंबर टाका.");
            }
        } while (choice != 4);

        scanner.close();
    }

    // नंबर (Integer) चेक करण्यासाठी स्पेशल मेथड
    public static int getValidInt(Scanner sc, String prompt, String errorMsg) {
        while (!sc.hasNextInt()) {
            if (!errorMsg.isEmpty()) System.out.print(errorMsg);
            sc.next(); // चुकीचे इनपुट पुसून टाकणे
        }
        return sc.nextInt();
    }

    // पैशांसाठी (Double) चेक करण्यासाठी स्पेशल मेथड
    public static double getValidDouble(Scanner sc, String prompt, String errorMsg) {
        while (!sc.hasNextDouble()) {
            if (!errorMsg.isEmpty()) System.out.print(errorMsg);
            sc.next(); // चुकीचे इनपुट पुसून टाकणे
        }
        return sc.nextDouble();
    }
}