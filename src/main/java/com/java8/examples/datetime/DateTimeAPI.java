package com.java8.examples.datetime;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Demonstrates Date/Time API - a new date and time API introduced in Java 8
 * The new API is immutable, thread-safe, and provides better functionality than
 * the old Date/Calendar classes
 */
public class DateTimeAPI {

    /**
     * Example 1: LocalDate - represents a date without time
     */
    public void localDateExample() {
        System.out.println("=== LocalDate Example ===");

        // Current date
        LocalDate today = LocalDate.now();
        System.out.println("Today: " + today);

        // Specific date
        LocalDate specificDate = LocalDate.of(2023, 12, 25);
        System.out.println("Specific date: " + specificDate);

        // Parse from string
        LocalDate parsedDate = LocalDate.parse("2023-06-15");
        System.out.println("Parsed date: " + parsedDate);

        // Get components
        System.out.println("Year: " + today.getYear());
        System.out.println("Month: " + today.getMonth());
        System.out.println("Day of month: " + today.getDayOfMonth());
        System.out.println("Day of week: " + today.getDayOfWeek());
        System.out.println("Day of year: " + today.getDayOfYear());

        // Date arithmetic
        LocalDate tomorrow = today.plusDays(1);
        LocalDate nextWeek = today.plusWeeks(1);
        LocalDate nextMonth = today.plusMonths(1);
        LocalDate nextYear = today.plusYears(1);

        System.out.println("Tomorrow: " + tomorrow);
        System.out.println("Next week: " + nextWeek);
        System.out.println("Next month: " + nextMonth);
        System.out.println("Next year: " + nextYear);
    }

    /**
     * Example 2: LocalTime - represents a time without date
     */
    public void localTimeExample() {
        System.out.println("\n=== LocalTime Example ===");

        // Current time
        LocalTime now = LocalTime.now();
        System.out.println("Now: " + now);

        // Specific time
        LocalTime specificTime = LocalTime.of(14, 30, 45);
        System.out.println("Specific time: " + specificTime);

        // Parse from string
        LocalTime parsedTime = LocalTime.parse("09:15:30");
        System.out.println("Parsed time: " + parsedTime);

        // Get components
        System.out.println("Hour: " + now.getHour());
        System.out.println("Minute: " + now.getMinute());
        System.out.println("Second: " + now.getSecond());
        System.out.println("Nano: " + now.getNano());

        // Time arithmetic
        LocalTime inOneHour = now.plusHours(1);
        LocalTime in30Minutes = now.plusMinutes(30);
        LocalTime in45Seconds = now.plusSeconds(45);

        System.out.println("In one hour: " + inOneHour);
        System.out.println("In 30 minutes: " + in30Minutes);
        System.out.println("In 45 seconds: " + in45Seconds);
    }

    /**
     * Example 3: LocalDateTime - represents both date and time
     */
    public void localDateTimeExample() {
        System.out.println("\n=== LocalDateTime Example ===");

        // Current date and time
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Now: " + now);

        // Specific date and time
        LocalDateTime specificDateTime = LocalDateTime.of(2023, 12, 25, 14, 30, 45);
        System.out.println("Specific date and time: " + specificDateTime);

        // Parse from string
        LocalDateTime parsedDateTime = LocalDateTime.parse("2023-06-15T09:15:30");
        System.out.println("Parsed date and time: " + parsedDateTime);

        // Combine LocalDate and LocalTime
        LocalDate date = LocalDate.of(2023, 6, 15);
        LocalTime time = LocalTime.of(14, 30);
        LocalDateTime combined = LocalDateTime.of(date, time);
        System.out.println("Combined: " + combined);

        // Get components
        System.out.println("Date part: " + now.toLocalDate());
        System.out.println("Time part: " + now.toLocalTime());

        // DateTime arithmetic
        LocalDateTime tomorrow = now.plusDays(1);
        LocalDateTime nextHour = now.plusHours(1);
        LocalDateTime nextWeek = now.plusWeeks(1);

        System.out.println("Tomorrow: " + tomorrow);
        System.out.println("Next hour: " + nextHour);
        System.out.println("Next week: " + nextWeek);
    }

    /**
     * Example 4: ZonedDateTime - represents date and time with timezone
     */
    public void zonedDateTimeExample() {
        System.out.println("\n=== ZonedDateTime Example ===");

        // Current date and time with timezone
        ZonedDateTime now = ZonedDateTime.now();
        System.out.println("Now with timezone: " + now);

        // Specific timezone
        ZonedDateTime tokyoTime = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        System.out.println("Tokyo time: " + tokyoTime);

        // Convert between timezones
        ZonedDateTime newYorkTime = now.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("New York time: " + newYorkTime);

        // List available timezones
        System.out.println("Available timezones:");
        ZoneId.getAvailableZoneIds().stream()
                .filter(zone -> zone.contains("America"))
                .limit(5)
                .forEach(System.out::println);
    }

    /**
     * Example 5: Duration - represents a time span
     */
    public void durationExample() {
        System.out.println("\n=== Duration Example ===");

        // Duration between two times
        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(17, 30);
        Duration workDuration = Duration.between(start, end);

        System.out.println("Work duration: " + workDuration);
        System.out.println("Hours: " + workDuration.toHours());
        System.out.println("Minutes: " + workDuration.toMinutes());
        System.out.println("Seconds: " + workDuration.getSeconds());

        // Duration arithmetic
        Duration breakTime = Duration.ofMinutes(30);
        Duration totalTime = workDuration.plus(breakTime);
        System.out.println("Total time with break: " + totalTime);

        // Duration between dates
        LocalDateTime startDateTime = LocalDateTime.of(2023, 1, 1, 0, 0);
        LocalDateTime endDateTime = LocalDateTime.of(2023, 12, 31, 23, 59);
        Duration yearDuration = Duration.between(startDateTime, endDateTime);
        System.out.println("Year duration in days: " + yearDuration.toDays());
    }

    /**
     * Example 6: Period - represents a date span
     */
    public void periodExample() {
        System.out.println("\n=== Period Example ===");

        // Period between two dates
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        LocalDate today = LocalDate.now();
        Period age = Period.between(birthDate, today);

        System.out.println("Age: " + age.getYears() + " years, " +
                age.getMonths() + " months, " +
                age.getDays() + " days");

        // Period arithmetic
        Period oneYear = Period.ofYears(1);
        Period oneMonth = Period.ofMonths(1);
        Period oneWeek = Period.ofWeeks(1);

        System.out.println("One year: " + oneYear);
        System.out.println("One month: " + oneMonth);
        System.out.println("One week: " + oneWeek);

        // Add period to date
        LocalDate nextYear = today.plus(oneYear);
        LocalDate nextMonth = today.plus(oneMonth);
        System.out.println("Next year: " + nextYear);
        System.out.println("Next month: " + nextMonth);
    }

    /**
     * Example 7: DateTimeFormatter - for formatting and parsing
     */
    public void dateTimeFormatterExample() {
        System.out.println("\n=== DateTimeFormatter Example ===");

        LocalDateTime now = LocalDateTime.now();

        // Predefined formatters
        System.out.println("ISO format: " + now.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        System.out.println("ISO date: " + now.format(DateTimeFormatter.ISO_LOCAL_DATE));
        System.out.println("ISO time: " + now.format(DateTimeFormatter.ISO_LOCAL_TIME));

        // Custom formatters
        DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("Custom format: " + now.format(customFormatter));

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Date format: " + now.format(dateFormatter));

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println("Time format: " + now.format(timeFormatter));

        // Parse using formatter
        String dateString = "15/06/2023";
        LocalDate parsedDate = LocalDate.parse(dateString, dateFormatter);
        System.out.println("Parsed date: " + parsedDate);
    }

    /**
     * Example 8: TemporalAdjusters - for complex date calculations
     */
    public void temporalAdjustersExample() {
        System.out.println("\n=== TemporalAdjusters Example ===");

        LocalDate today = LocalDate.now();

        // First day of month
        LocalDate firstDayOfMonth = today.with(TemporalAdjusters.firstDayOfMonth());
        System.out.println("First day of month: " + firstDayOfMonth);

        // Last day of month
        LocalDate lastDayOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());
        System.out.println("Last day of month: " + lastDayOfMonth);

        // First day of next month
        LocalDate firstDayOfNextMonth = today.with(TemporalAdjusters.firstDayOfNextMonth());
        System.out.println("First day of next month: " + firstDayOfNextMonth);

        // Next Monday
        LocalDate nextMonday = today.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        System.out.println("Next Monday: " + nextMonday);

        // Last day of year
        LocalDate lastDayOfYear = today.with(TemporalAdjusters.lastDayOfYear());
        System.out.println("Last day of year: " + lastDayOfYear);

        // Custom adjuster
        LocalDate nextBusinessDay = today.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        System.out.println("Next business day: " + nextBusinessDay);
    }

    /**
     * Example 9: ChronoUnit - for time unit calculations
     */
    public void chronoUnitExample() {
        System.out.println("\n=== ChronoUnit Example ===");

        LocalDateTime start = LocalDateTime.of(2023, 1, 1, 0, 0);
        LocalDateTime end = LocalDateTime.of(2023, 12, 31, 23, 59);

        // Calculate differences in various units
        long days = ChronoUnit.DAYS.between(start, end);
        long weeks = ChronoUnit.WEEKS.between(start, end);
        long months = ChronoUnit.MONTHS.between(start, end);
        long years = ChronoUnit.YEARS.between(start, end);

        System.out.println("Days between: " + days);
        System.out.println("Weeks between: " + weeks);
        System.out.println("Months between: " + months);
        System.out.println("Years between: " + years);

        // Add time units
        LocalDateTime plusDays = start.plus(365, ChronoUnit.DAYS);
        LocalDateTime plusWeeks = start.plus(52, ChronoUnit.WEEKS);
        LocalDateTime plusMonths = start.plus(12, ChronoUnit.MONTHS);

        System.out.println("Plus 365 days: " + plusDays);
        System.out.println("Plus 52 weeks: " + plusWeeks);
        System.out.println("Plus 12 months: " + plusMonths);
    }

    /**
     * Example 10: Practical Date/Time Operations
     */
    public void practicalDateTimeOperations() {
        System.out.println("\n=== Practical Date/Time Operations ===");

        // Calculate age
        LocalDate birthDate = LocalDate.of(1990, 5, 15);
        LocalDate today = LocalDate.now();
        int age = Period.between(birthDate, today).getYears();
        System.out.println("Age: " + age);

        // Calculate working days between two dates
        LocalDate startDate = LocalDate.of(2023, 1, 1);
        LocalDate endDate = LocalDate.of(2023, 12, 31);
        long workingDays = calculateWorkingDays(startDate, endDate);
        System.out.println("Working days in 2023: " + workingDays);

        // Find next business day
        LocalDate nextBusinessDay = findNextBusinessDay(today);
        System.out.println("Next business day: " + nextBusinessDay);

        // Calculate time until next meeting
        LocalDateTime nextMeeting = LocalDateTime.of(2023, 12, 25, 10, 0);
        Duration timeUntilMeeting = Duration.between(LocalDateTime.now(), nextMeeting);
        System.out.println("Time until meeting: " + timeUntilMeeting.toDays() + " days");

        // Format dates for display
        List<LocalDate> dates = Arrays.asList(
                LocalDate.of(2023, 1, 1),
                LocalDate.of(2023, 6, 15),
                LocalDate.of(2023, 12, 25));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        List<String> formattedDates = dates.stream()
                .map(formatter::format)
                .collect(Collectors.toList());
        System.out.println("Formatted dates: " + formattedDates);
    }

    // Helper methods
    private long calculateWorkingDays(LocalDate start, LocalDate end) {
        long days = ChronoUnit.DAYS.between(start, end);
        long weeks = days / 7;
        long workingDays = days - (weeks * 2); // Subtract weekends

        // Adjust for partial weeks
        LocalDate current = start.plusWeeks(weeks);
        while (current.isBefore(end) || current.isEqual(end)) {
            if (current.getDayOfWeek() == DayOfWeek.SATURDAY ||
                    current.getDayOfWeek() == DayOfWeek.SUNDAY) {
                workingDays--;
            }
            current = current.plusDays(1);
        }

        return workingDays;
    }

    private LocalDate findNextBusinessDay(LocalDate date) {
        LocalDate nextDay = date.plusDays(1);
        while (nextDay.getDayOfWeek() == DayOfWeek.SATURDAY ||
                nextDay.getDayOfWeek() == DayOfWeek.SUNDAY) {
            nextDay = nextDay.plusDays(1);
        }
        return nextDay;
    }

    /**
     * Run all date/time examples
     */
    public void runAllExamples() {
        localDateExample();
        localTimeExample();
        localDateTimeExample();
        zonedDateTimeExample();
        durationExample();
        periodExample();
        dateTimeFormatterExample();
        temporalAdjustersExample();
        chronoUnitExample();
        practicalDateTimeOperations();
    }
}
