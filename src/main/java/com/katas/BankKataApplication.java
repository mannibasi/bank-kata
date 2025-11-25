package com.katas;

public class BankKataApplication {
  public static void main(String[] args) {
    TransactionRepository transactionRepository = new TransactionRepository(new Clock());
    StatementPrinter statementPrinter = new StatementPrinter(new Console());
    Account account = new Account(transactionRepository, statementPrinter);

    account.deposit(1000);
    account.withdraw(400);
    account.deposit(100);

    account.printStatement();
  }
}
