package service.impl;

import domain.Account;
import domain.Transaction;
import domain.Type;
import repository.AccountRepository;
import repository.TransactionRepository;
import service.BankService;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
//import java.util.*;
//import java.lang.String;
import java.util.UUID;
import java.util.stream.Collectors;

public class BankServiceImpl implements BankService{

    private  final AccountRepository accountRepository = new AccountRepository();
    private  final TransactionRepository transactionRepository = new TransactionRepository();

//    @Override
//    public String openAccont(String name, String email, String accountType) {
//        return "";
//    }
//    @Override
//    public String openAccont() {
//        return "";
//    }

    @Override
    public String openAccount(String name, String email, String accountType) {
        String customerid = UUID.randomUUID().toString();
//        String accountNumber = UUID.randomUUID().toString();

        String accountNumber = getAccountNumber();
        Account account = new Account(accountNumber,customerid, (double) 0,accountType);
        accountRepository.save(account);
        return accountNumber;
    }

    @Override
    public List<Account> listAccount() {
        return accountRepository.findall().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, Double amount, String deposit) {
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found: "+ accountNumber));
        account.setBalance(account.getBalance() + amount);
        String note = "";
        Transaction transaction = new Transaction(account.getAccountNumber(),amount,
                UUID.randomUUID().toString(), LocalDateTime.now(),note, Type.DEPOSITE);
        transactionRepository.add(transaction);
    }

    @Override
    public void withdraw(String accountNumber, Double amount, String note) {
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found: "+ accountNumber));
        if(account.getBalance().compareTo(amount) < 0)
            throw new RuntimeException("insufficient balance");
        account.setBalance(account.getBalance() - amount);
//        String note = "";
        Transaction transaction = new Transaction(account.getAccountNumber(),amount,
                UUID.randomUUID().toString(), LocalDateTime.now(),note, Type.WITHDRAWN);
        transactionRepository.add(transaction);
    }

    @Override
    public void transfer(String fromAcc, String toAcc, Double amount, String note) {
        if (fromAcc.equals(toAcc))
            throw new RuntimeException("Cannot transfer to your own account");
        Account from = accountRepository.findByNumber(fromAcc)
                .orElseThrow(() -> new RuntimeException("Account not found: "+ fromAcc));
        Account to = accountRepository.findByNumber(toAcc)
                .orElseThrow(() -> new RuntimeException("Account not found: "+ toAcc));
        if(from.getBalance().compareTo(amount) < 0)
            throw new RuntimeException("insufficient balance");

        from.setBalance(from.getBalance()-amount);
        to.setBalance(to.getBalance()+amount);
        Transaction fromtransaction = new Transaction(from.getAccountNumber(),amount,
                UUID.randomUUID().toString(),LocalDateTime.now(),note,Type.TRANSFER_OUT);
        transactionRepository.add(fromtransaction);

        Transaction totranscation = new Transaction(to.getAccountNumber(),amount,
                UUID.randomUUID().toString(),LocalDateTime.now(),note,Type.TRANSFER_IN);
        transactionRepository.add(totranscation);
    }

    private  String getAccountNumber() {
        int size = accountRepository.findall().size() + 1;
        return String.format("AC%06d", size);
    }





}
