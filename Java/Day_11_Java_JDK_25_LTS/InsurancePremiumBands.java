package day11;

import java.util.List;

public class InsurancePremiumBands {
    record Applicant(String name, int age, double heightMetres, double weightKg,
                     boolean smoker, int termYears) {}

    static double bmi(Applicant a) {
        if (a.heightMetres() <= 0 || a.weightKg() <= 0)
            throw new IllegalArgumentException("Height and weight must be positive");
        return a.weightKg() / (a.heightMetres() * a.heightMetres());
    }

    static double bmiLoading(double bmi) {
        if (bmi < 18.5) return 0.10;
        if (bmi < 25.0) return 0.00;
        if (bmi < 30.0) return 0.10;
        return 0.20;
    }

    static double basePremium(Applicant a) {
        // Guarded record patterns require Java 21+; this assignment targets JDK 25.
        return switch (a) {
            case Applicant p when p.age() >= 18 && p.age() <= 30 && p.termYears() <= 10 -> 8000.0;
            case Applicant p when p.age() >= 18 && p.age() <= 30 -> 9500.0;
            case Applicant p when p.age() >= 31 && p.age() <= 45 && p.termYears() <= 10 -> 11000.0;
            case Applicant p when p.age() >= 31 && p.age() <= 45 -> 13000.0;
            case Applicant p when p.age() >= 46 && p.age() <= 60 && p.termYears() <= 10 -> 15000.0;
            case Applicant p when p.age() >= 46 && p.age() <= 60 -> 17500.0;
            default -> 0.0;
        };
    }

    static void printPremium(Applicant a) {
        double index = bmi(a);
        double loading = bmiLoading(index) + (a.smoker() ? 0.15 : 0.0);
        double base = basePremium(a);
        // Premium = base x (1 + BMI loading + smoker loading).
        double premium = base * (1.0 + loading);
        System.out.printf("%-8s BMI %.1f, loading %.0f%%, base %.2f, premium %.2f%n",
                a.name(), index, loading * 100, base, premium);
    }

    public static void main(String[] args) {
        var applicants = List.of(
            new Applicant("Anu", 24, 1.65, 58, false, 10),
            new Applicant("Bharat", 32, 1.75, 82, true, 15),
            new Applicant("Cathy", 41, 1.60, 70, false, 10),
            new Applicant("Deepak", 49, 1.72, 90, true, 20),
            new Applicant("Esha", 29, 1.68, 72, false, 15),
            new Applicant("Farid", 55, 1.70, 68, false, 10),
            new Applicant("Geeta", 37, 1.58, 52, true, 12),
            new Applicant("Hari", 63, 1.74, 76, false, 10)
        );

        batch: for (var a : applicants) {
            if (a.age() < 18 || a.age() > 60) {
                System.out.println("Batch stopped: ineligible applicant " + a.name());
                break batch;
            }
            printPremium(a);
        }

        System.out.println("\nMemory model: local references and primitive local variables belong to the current stack frame. "
                + "Applicant record objects and the List object are heap objects. When an object is no longer reachable, "
                + "it becomes eligible for garbage collection; collection timing is JVM-controlled.");
    }
}
