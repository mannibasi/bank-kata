package com.katas;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StatementPrinter {
  public static final String STATEMENT_HEADER = "DATE | AMOUNT | BALANCE";
  private Console console;
  private DecimalFormat decimalFormatter = new DecimalFormat("#.00");

  public StatementPrinter(Console console) {
    this.console = console;
  }

  public void print(List<Transaction> transactions) {
    console.printLine(STATEMENT_HEADER);
    printStatementLines(transactions);
  }

  private List<Transaction> sortTransactionsByDate(List<Transaction> transactions) {
    List<Transaction> sorted = new ArrayList<>(transactions);
    sorted.sort(Comparator.comparing(Transaction::date));
    return sorted;
  }

  private List<String> buildStatementLines(List<Transaction> sortedTransactions) {
    int runningBalance = 0;
    List<String> lines = new ArrayList<>();
    for (Transaction transaction : sortedTransactions) {
      runningBalance += transaction.amount();
      lines.add(transaction.date() + " | " +
          decimalFormatter.format(transaction.amount()) + " | " +
          decimalFormatter.format(runningBalance));
    }
    Collections.reverse(lines);
    return lines;
  }

  private void printStatementLines(List<Transaction> transactions) {
    List<Transaction> sorted = sortTransactionsByDate(transactions);
    List<String> lines = buildStatementLines(sorted);
    lines.forEach(console::printLine);
  }

}
