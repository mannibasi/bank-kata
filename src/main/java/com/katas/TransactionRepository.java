package com.katas;

import java.util.ArrayList;
import java.util.List;

import static java.util.Collections.unmodifiableList;

public class TransactionRepository {
  private final Clock clock;
  private List<Transaction> transactions = new ArrayList<>();

  public TransactionRepository(Clock clock) {
    this.clock = clock;
  }

  public void addDeposit(int i) {
    Transaction deposit = new Transaction(clock.todayAsString(), i);
    transactions.add(deposit);
  }

  public void addWithdrawal(int i) {
    Transaction withdrawal = new Transaction(clock.todayAsString(), -i);
    transactions.add(withdrawal);
  }

  public List<Transaction> allTransactions() {
    return unmodifiableList(transactions);
  }
}
