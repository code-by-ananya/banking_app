package service;

import domain.Account;

import java.util.List;

public interface BankService {
//    String openAccont(String name,String email,String accountType);

//    String openAccont();

    String openAccount(String name, String email, String accounttype);

    List<Account > listAccount();

    void deposit(String accountNumber, Double amount, String note);

    void withdraw(String accountNumber, Double amount, String withdrawl);

    void transfer(String from, String to, Double amount, String transfered);
}
