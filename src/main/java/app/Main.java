package app;

import service.BankService;
import service.impl.BankServiceImpl;

//import java.awt.*;
//import java.util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankService bankService = new BankServiceImpl();
        boolean running = true;
        System.out.println("welcome to console bank");
        while(running){
            System.out.println("""
                1) Open Account
                2) Deposit
                3) Withdraw
                4) Transfer
                5) Account Statement
                6) List Account
                7) Search Accounts By Customer Name
                0) Exit
                """);
            System.out.println("CHOOSE: ");
            String choice = scanner.nextLine().trim();
            System.out.println("CHOICE: "+ choice);

            switch (choice){
                case "1" -> openAccount(scanner, bankService);
                case "2" -> deposit(scanner, bankService);
                case "3" -> withdraw(scanner, bankService);
                case "4" -> transfer(scanner, bankService);
                case "5" -> statement(scanner);
                case "6" -> listAccounts(scanner,bankService);
                case "7" -> searchAccounts(scanner);
                case "0" -> running = false;
            }
        }
    }

    private static void openAccount(Scanner scanner,BankService bankService) {
        System.out.println("customer name: ");
        String name = scanner.nextLine().trim();
        System.out.println("customer email: ");
        String email = scanner.nextLine().trim();
        System.out.println("account type(SAVING/CURRENT): ");
        String type = scanner.nextLine().trim();
        System.out.println("initial deposit(optional,blank for 0): ");
        String amountStr = scanner.nextLine().trim();
        double initial = Double.valueOf(amountStr);
        String accountNumber = bankService.openAccount(name,email,type);
        if(initial > 0)
            bankService.deposit(accountNumber, initial, "initial deposite");
        System.out.println(("account opened: "+ accountNumber));

    }

    private static void deposit(Scanner scanner, BankService bankService) {
        System.out.println("Account Number: ");
        String accountNumber = scanner.nextLine().trim();
        System.out.println("Amount: ");
        Double amount = Double.valueOf(scanner.nextLine().trim());
        bankService.deposit(accountNumber,amount,"deposit");
        System.out.println("deposited");
    }

    private static void withdraw(Scanner scanner, BankService bankService) {
        System.out.println("Account Number: ");
        String accountNumber = scanner.nextLine().trim();
        System.out.println("Amount: ");
        Double amount = Double.valueOf(scanner.nextLine().trim());
        bankService.withdraw(accountNumber, amount, "withdrawl");
        System.out.println("Withdrawn");
    }

    private static void transfer(Scanner scanner, BankService bankService) {
        System.out.println(" From account: ");
        String from = scanner.nextLine().trim();
        System.out.println(" To account: ");
        String to = scanner.nextLine().trim();
        System.out.println("Amount: ");
        Double amount = Double.valueOf(scanner.nextLine().trim());
        bankService.transfer(from,to, amount, "transfered");
        System.out.println("transferd");
    }

    private static void statement(Scanner scanner) {
    }

    private static void listAccounts(Scanner scanner,BankService bankService) {
        bankService.listAccount().forEach(a -> {
            System.out.println(a.getAccountNumber() + " | " + a.getAccountType() + " | "+a.getBalance());
        });
    }

    private static void searchAccounts(Scanner scanner) {
    }


}
