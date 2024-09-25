package com.huweiming.utils;

import org.junit.Test;
import java.time.*;
import static org.junit.Assert.*;

public class DateUtilsTest {

    @Test
    public void testFormatDate() {
        LocalDate date = LocalDate.of(2024, 1, 15);
        assertEquals("2024-01-15", DateUtils.formatDate(date));
    }

    @Test
    public void testFormatDateTime() {
        LocalDateTime dt = LocalDateTime.of(2024, 1, 15, 10, 30, 0);
        assertEquals("2024-01-15 10:30:00", DateUtils.formatDateTime(dt));
    }

    @Test
    public void testParseDate() {
        LocalDate date = DateUtils.parseDate("2024-01-15");
        assertEquals(2024, date.getYear());
        assertEquals(1, date.getMonthValue());
        assertEquals(15, date.getDayOfMonth());
    }

    @Test
    public void testDaysBetween() {
        LocalDate start = LocalDate.of(2024, 1, 1);
        LocalDate end = LocalDate.of(2024, 1, 31);
        assertEquals(30, DateUtils.daysBetween(start, end));
    }

    @Test
    public void testIsWeekend() {
        LocalDate saturday = LocalDate.of(2024, 9, 21);
        LocalDate monday = LocalDate.of(2024, 9, 23);
        assertTrue(DateUtils.isWeekend(saturday));
        assertFalse(DateUtils.isWeekend(monday));
    }

    @Test
    public void testStartAndEndOfMonth() {
        LocalDate date = LocalDate.of(2024, 2, 15);
        assertEquals(LocalDate.of(2024, 2, 1), DateUtils.startOfMonth(date));
        assertEquals(LocalDate.of(2024, 2, 29), DateUtils.endOfMonth(date));
    }
}
