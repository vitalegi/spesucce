package it.vitalegi.spesucce.stats;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalAdjusters;
import java.time.temporal.TemporalUnit;

/**
 * Granularita' dei periodi: {@code unit} e' l'unita' di date_trunc di PostgreSQL, {@code step} l'intervallo tra
 * l'inizio di un periodo e il successivo. I trimestri sono quelli di calendario (gennaio, aprile, luglio, ottobre).
 */
public enum Granularity {
    DAY("day", "1 day", ChronoUnit.DAYS),
    WEEK("week", "1 week", ChronoUnit.WEEKS),
    MONTH("month", "1 month", ChronoUnit.MONTHS),
    QUARTER("quarter", "3 months", IsoFields.QUARTER_YEARS),
    YEAR("year", "1 year", ChronoUnit.YEARS);

    private final String unit;
    private final String step;
    private final TemporalUnit temporalUnit;

    Granularity(String unit, String step, TemporalUnit temporalUnit) {
        this.unit = unit;
        this.step = step;
        this.temporalUnit = temporalUnit;
    }

    public String unit() {
        return unit;
    }

    public String step() {
        return step;
    }

    /** Numero di periodi tra due date, estremi inclusi. */
    public long periods(LocalDate from, LocalDate to) {
        return temporalUnit.between(truncate(from), truncate(to)) + 1;
    }

    LocalDate truncate(LocalDate date) {
        return switch (this) {
            case DAY -> date;
            case WEEK -> date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            case MONTH -> date.withDayOfMonth(1);
            case QUARTER -> date.with(IsoFields.DAY_OF_QUARTER, 1);
            case YEAR -> date.withDayOfYear(1);
        };
    }
}
