package day11;

import java.util.List;

public class UtilityBillingCalculator {
    enum Category { DOMESTIC, COMMERCIAL, INDUSTRIAL }

    static double energyCharge(int units) {
        if (units < 0) throw new IllegalArgumentException("Units cannot be negative");
        int remaining = units;
        int first = Math.min(remaining, 100); remaining -= first;
        int second = Math.min(remaining, 100); remaining -= second;
        int third = Math.min(remaining, 200); remaining -= third;
        return first * 1.50 + second * 2.50 + third * 4.00 + remaining * 6.00;
    }

    static double fixedCharge(Category category) {
        return switch (category) {
            case DOMESTIC -> 50.0;
            case COMMERCIAL -> 150.0;
            case INDUSTRIAL -> 300.0;
        };
    }

    static double bill(int units, Category category, boolean late, boolean online) {
        double subtotal = energyCharge(units) + fixedCharge(category);
        // Parentheses make the intended precedence explicit: surcharge is applied before rebate.
        double afterSurcharge = late ? subtotal * 1.02 : subtotal;
        return online ? afterSurcharge * 0.99 : afterSurcharge;
    }

    static void castingExamples() {
        int a = 5 / 2;                 // integer division -> 2
        double b = 5 / 2.0;            // floating-point division -> 2.5
        int overflow = Integer.MAX_VALUE + 1; // wraps to Integer.MIN_VALUE
        double amount = 123.99;
        int truncated = (int) amount; // truncates fractional part
        System.out.printf("Casting: 5/2=%d, 5/2.0=%.1f, overflow=%d, (int)123.99=%d%n",
                a, b, overflow, truncated);
    }

    public static void main(String[] args) {
        int[] boundaryValues = {100, 101, 200, 201, 400, 401};
        System.out.println("Boundary tests (domestic, no surcharge/rebate):");
        for (int units : boundaryValues)
            System.out.printf("%3d units -> %.2f%n", units, bill(units, Category.DOMESTIC, false, false));

        System.out.println("\n12-month statement:");
        for (int month = 1; month <= 12; month++) {
            int units = 80 + (month * 17) % 360;
            System.out.printf("Month %02d: %d units, bill %.2f%n",
                    month, units, bill(units, Category.DOMESTIC, month % 6 == 0, month % 2 == 0));
        }

        System.out.println("\nMeter-reading loop (0 stops):");
        int[] readings = {120, 145, 132, 0};
        int index = 0, reading;
        do {
            reading = readings[index++];
            if (reading != 0) System.out.println("Recorded reading: " + reading);
        } while (reading != 0 && index < readings.length);

        castingExamples();
    }
}
