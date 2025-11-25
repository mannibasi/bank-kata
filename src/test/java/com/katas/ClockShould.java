package com.katas;

import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;

public class ClockShould {
  @Test
  public void return_todays_date_in_dd_MM_yyyy_format() {
    Clock clock = new TestableClock();
    String date = clock.todayAsString();
    assertThat(date, is("24/04/2015"));
  }

  private class TestableClock extends Clock {
    @Override
    protected java.time.LocalDate getToday() {
      return java.time.LocalDate.of(2015, 4, 24);
    }
  }
}
