package demo.java;
//Class representing a Bank Account
public class Account {
 private String accountNumber;
 private String accountHolderName;
 private double balance;
 private int pin; // Secret PIN for security

 // Constructor to initialize account properties
 public Account(String accountNumber, String accountHolderName, double initialBalance, int pin) {
     this.accountNumber = accountNumber;
     this.accountHolderName = accountHolderName;
     this.pin = pin;
     if (initialBalance >= 0) {
         this.balance = initialBalance;
     } else {
         this.balance = 0;
     }
 }

 // Method to check if entered PIN is correct
 public boolean checkPin(int enteredPin) {
     return this.pin == enteredPin;
 }

 public String getAccountNumber() { return accountNumber; }
 public String getAccountHolderName() { return accountHolderName; }
 public double getBalance() { return balance; }

 // Method to deposit money
 public void deposit(double amount) {
     if (amount > 0) {
         balance += amount;
         System.out.println("₹" + amount + " यशस्वीरीत्या जमा झाले. / Deposited successfully.");
     } else {
         System.out.println("अवैध रक्कम! / Invalid Amount!");
     }
 }

 // Method to withdraw money
 public void withdraw(double amount) {
     if (amount > 0 && amount <= balance) {
         balance -= amount;
         System.out.println("₹" + amount + " यशस्वीरीत्या काढले गेले. / Withdrawn successfully.");
     } else if (amount > balance) {
         System.out.println("खात्यात अपुरी रक्कम आहे! / Insufficient balance!");
     } else {
         System.out.println("अवैध रक्कम! / Invalid Amount!");
     }
 }

 // Method to display account details
 public void displayAccountInfo() {
     System.out.println("\n--- खाते तपशील / Account Info ---");
     System.out.println("खाते क्रमांक / Acc No: " + accountNumber);
     System.out.println("खातेदार / Name: " + accountHolderName);
     System.out.println("सध्याची शिल्लक / Balance: ₹" + balance);
     System.out.println("---------------------------------");
 }
}
