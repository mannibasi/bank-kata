package com.katas;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static com.katas.StatementPrinter.STATEMENT_HEADER;
import static java.util.Arrays.asList;
import static java.util.Collections.EMPTY_LIST;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)
public class StatementPrinterShould {

  private static final List<Transaction> NO_TRANSACTIONS = EMPTY_LIST;

  @Mock
  Console console;

  private StatementPrinter statementPrinter;

  @Before
  public void initialise() {
    statementPrinter = new StatementPrinter(console);
  }

  @Test
  public void always_print_the_header() {
    statementPrinter.print(NO_TRANSACTIONS);
    verify(console).printLine(STATEMENT_HEADER);
  }

  @Test
  public void print_transactions_in_reverse_chronological_order() {
    Transaction deposit_1 = new Transaction("01/04/2014", 1000);
    Transaction withdrawal_1 = new Transaction("02/04/2014", -100);
    Transaction deposit_2 = new Transaction("10/04/2014", 500);

    List<Transaction> transactionList = asList(deposit_1, withdrawal_1, deposit_2);

    statementPrinter.print(transactionList);

    verify(console).printLine(STATEMENT_HEADER);
    verify(console).printLine("10/04/2014 | 500.00 | 1400.00");
    verify(console).printLine("02/04/2014 | -100.00 | 900.00");
    verify(console).printLine("01/04/2014 | 1000.00 | 1000.00");
  }

}
