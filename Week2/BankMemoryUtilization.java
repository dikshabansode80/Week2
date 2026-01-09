/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Admin
 */
class BankAccount
{
    // -------- STATIC DATA MEMBER (Shared Memory) --------
    static String bankName = "State Bank of India"; // same for all customers
    static int totalAccounts = 0;

    // -------- NON-STATIC DATA MEMBERS (Separate Memory) --------
    int accountNumber;
    String holderName;
    String ifscCode;   // different for different branches
    double balance;

    // -------- CONSTRUCTOR --------
    BankAccount(int accNo, String name, String ifsc, double bal)
    {
        accountNumber = accNo;
        holderName = name;
        ifscCode = ifsc;
        balance = bal;
        totalAccounts++;
    }

    // -------- NON-STATIC METHOD --------
    void displayAccount()
    {
        System.out.println("Bank Name      : " + bankName);  // static
        System.out.println("Account No     : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("IFSC Code      : " + ifscCode);
        System.out.println("Balance        : " + balance);
        System.out.println("-----------------------------------");
    }

    // -------- STATIC METHOD --------
    static void showBankName()
    {
        System.out.println("Bank Name : " + bankName);
    }
    static void displayTotalAccounts()
    {
        System.out.println("Total Accounts in Bank: " + totalAccounts);
    }
}

// -------- MAIN CLASS --------
public class BankMemoryUtilization
{
    public static void main(String[] args)
    {
        System.out.println("---- Bank Account Memory Utilization Example ----\n");

        // Create 4 bank accounts
        BankAccount a1 = new BankAccount(1001, "Rahul", "SBIN0001234", 50000);
        BankAccount a2 = new BankAccount(1002, "Priya", "SBIN0005678", 35000);
        BankAccount a3 = new BankAccount(1003, "Amit",  "SBIN0009999", 62000);
        BankAccount a4 = new BankAccount(1004, "Neha",  "SBIN0004321", 28000);

        // Show shared bank name using static method
        BankAccount.showBankName();
        System.out.println();

        // Display all accounts
        a1.displayAccount();
        a2.displayAccount();
        a3.displayAccount();
        a4.displayAccount();
        
         // Call static method using class name
        BankAccount.displayTotalAccounts();
    }
}
