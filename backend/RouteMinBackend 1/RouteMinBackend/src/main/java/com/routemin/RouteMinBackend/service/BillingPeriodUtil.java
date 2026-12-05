package com.routemin.RouteMinBackend.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class BillingPeriodUtil {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ISO_LOCAL_DATE;

    private BillingPeriodUtil() {
        // Utility class. Object creation is not required.
    }

    public static String currentPeriod(LocalDate date) {

        LocalDate start = date.withDayOfMonth(1);

        LocalDate end = date.withDayOfMonth(
                date.lengthOfMonth()
        );

        return start.format(FORMATTER)
                + " - "
                + end.format(FORMATTER);
    }
}
