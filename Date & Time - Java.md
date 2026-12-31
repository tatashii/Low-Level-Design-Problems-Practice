
```markdown
# Java Date & Time API 

A concise reference guide covering the core Java Date & Time API concepts used when building the pricing logic for a Parking Lot Low-Level Design (LLD) system.

## Table of Contents

- [Core Classes & Creation](#core-classes--creation)
- [Modifying Date & Time (Immutability)](#modifying-date--time-immutability)
- [Formatting & Parsing](#formatting--parsing)
- [Reading Parts & Day of Week](#reading-parts--day-of-week)
- [Comparing Dates & Times](#comparing-dates--times)
- [Calculating Differences](#calculating-differences)
- [Rounding Time Up](#rounding-time-up)
- [Topics to Explore Next](#topics-to-explore-next)
- [Key Takeaways](#key-takeaways)

## Core Classes & Creation

Java provides three primary local classes: `LocalDate`, `LocalTime`, and `LocalDateTime`. Each can be created using `now()`, `of()`, or `parse()`.

```java
// Current date / time
LocalDate today = LocalDate.now();
LocalTime currentTime = LocalTime.now();
LocalDateTime now = LocalDateTime.now();

// Specific values using of()
LocalTime specificTime = LocalTime.of(2, 2, 2);
LocalDateTime entry = LocalDateTime.of(2026, 12, 30, 9, 15);

// From a string using parse()
LocalTime parsedTime = LocalTime.parse("02:15:03");
```

- `now()` grabs the current date or time.
- `of()` builds an instance from explicit numeric values.
- `parse()` converts a formatted string into a date/time object.

## Modifying Date & Time (Immutability)

Date and time objects are immutable—adding or subtracting always returns a **new** object rather than modifying the original.

```java
LocalDateTime later = entry.plusHours(2).plusMinutes(30);
LocalDate due = today.plusDays(14);
LocalDate lastWeek = today.minusWeeks(1);
```

Methods like `plusHours()`, `plusMinutes()`, `plusDays()`, and `minusWeeks()` can be chained cleanly.

## Formatting & Parsing

Use `DateTimeFormatter` to convert date/time objects to strings and parse custom-formatted strings back into objects.

```java
// Pattern tokens: MM = month, mm = minutes, HH = 24-hour clock
DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
String formattedDate = LocalDate.now().format(dateFormatter);

DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
String text = entry.format(dateTimeFormatter);               // "2026-12-30 09:15"
LocalDateTime parsed = LocalDateTime.parse(text, dateTimeFormatter);
```

- `MM` represents **month**, while `mm` represents **minutes**.
- Pass the same `DateTimeFormatter` to `parse()` when reading non-default formats.

## Reading Parts & Day of Week

Extract individual components from a `LocalDateTime` or check the day of the week (for example, to detect weekends or print readable names).

```java
LocalTime time = entry.toLocalTime();
LocalDate date = entry.toLocalDate();
int hour = entry.getHour();

DayOfWeek day = entry.getDayOfWeek();
boolean weekend = day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY; // varies by country

String dayName = entry.getDayOfWeek()
    .getDisplayName(TextStyle.FULL_STANDALONE, Locale.ENGLISH);
```

`getDisplayName()` formats the enum value into a human-readable string using a specified `TextStyle` and `Locale`.

## Comparing Dates & Times

Compare objects using `isBefore()`, `isAfter()`, `isEqual()`, `equals()`, or `compareTo()`.

```java
private final LocalTime startTime = LocalTime.of(12, 0); // 12pm
private final LocalTime endTime = LocalTime.of(19, 0);   // 7pm

// Inclusive peak-hour check: 12pm <= currentHour <= 7pm
public boolean isPeak(LocalTime currentHour) {
    return !currentHour.isBefore(startTime) && !currentHour.isAfter(endTime);
}
```

Combining `!isBefore()` and `!isAfter()` creates an inclusive range check. For sorting collections:

```java
entry.isEqual(later);
entry.compareTo(later); // negative, zero, or positive
tickets.sort(Comparator.comparing(Ticket::getEntryTime));
```

## Calculating Differences

Choose the right class depending on whether you are measuring time, a single unit, or calendar dates:

- **`Duration`**: Best for time-based differences (hours, minutes, seconds) between `LocalTime` or `LocalDateTime`.
- **`ChronoUnit`**: Gives the difference directly in a specific unit (`SECONDS`, `MINUTES`, `HOURS`, `DAYS`).
- **`Period`**: Only works with dates (`LocalDate`) to get years, months, and days.

```java
LocalDateTime entryTime = LocalDateTime.now();
LocalDateTime exitTime = entryTime.plusHours(2);

// Using Duration
Duration d = Duration.between(entryTime, exitTime);
long dSeconds = d.toSeconds();
long dMinutes = d.toMinutes();
long dHours = d.toHours();

// Using ChronoUnit
long seconds = ChronoUnit.SECONDS.between(entryTime, exitTime);
long minutes = ChronoUnit.MINUTES.between(entryTime, exitTime);
long hours = ChronoUnit.HOURS.between(entryTime, exitTime);
long days = ChronoUnit.DAYS.between(entryTime, exitTime);

// Using Period (dates only)
Period p = Period.between(
    entryTime.toLocalDate(),
    exitTime.toLocalDate().plusYears(1).plusMonths(3).plusDays(25)
);
System.out.println(p.getYears() + "y " + p.getMonths() + "m " + p.getDays() + "d");
```

## Rounding Time Up

When calculating billable parking minutes from seconds, integer division can round up cleanly:

```java
// Round up any partial minute (1 to 59 seconds adds 1 minute)
long seconds = Duration.between(entry, exit).getSeconds();
long minutes = (seconds + 59) / 60;

// Round up only above 30 seconds (31 to 59 count, 1 to 30 are dropped)
long roundedMinutes = (seconds + 29) / 60;
```

## Topics to Explore Next

- `Instant` & `Zone` (time zones and timestamps — not covered in these notes yet).

## Key Takeaways

1. Use `LocalDate`, `LocalTime`, and `LocalDateTime` with `now()`, `of()`, and `parse()` for local date/time handling.
2. Date/time objects are immutable—`plus*` and `minus*` always return a new instance.
3. Combine `!isBefore()` and `!isAfter()` for clean inclusive range checks (like peak pricing hours).
4. Pick `Duration` for time-based spans, `ChronoUnit` for single-unit differences, and `Period` strictly for dates.
5. Watch pattern casing in `DateTimeFormatter`: `MM` is month, `mm` is minutes.
6. Use integer arithmetic (`(seconds + 59) / 60` or `(seconds + 29) / 60`) to round billable parking minutes.

```
