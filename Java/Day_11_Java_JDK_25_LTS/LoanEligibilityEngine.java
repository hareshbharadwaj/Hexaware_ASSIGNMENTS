package day11;

import java.util.List;

public class LoanEligibilityEngine {
    record Applicant(String name, int age, double monthlyIncome, double emi,
                     int creditScore, String employmentType, int existingLoans) {}

    record Offer(String product, double annualRate) {}

    static Offer offerFor(int score) {
        return switch ((Object) score) {
            case Integer s when s >= 800 -> new Offer("Premium", 8.0);
            case Integer s when s >= 750 -> new Offer("Preferred", 9.0);
            case Integer s when s >= 700 -> new Offer("Standard", 10.5);
            case Integer s when s >= 650 -> new Offer("Basic", 12.0);
            default -> new Offer("Not eligible", 0.0);
        };
    }

    static String decide(Applicant a) {
        if (a.age() < 21 || a.age() > 60) return "REJECT: age";
        if (a.monthlyIncome() <= 0 || a.emi() < 0) return "REJECT: income/EMI";
        if (a.emi() / a.monthlyIncome() > 0.40) return "REJECT: EMI ratio";
        if (a.creditScore() < 650 || a.creditScore() > 900) return "REJECT: score";
        if (!a.employmentType().equalsIgnoreCase("salaried")
                && !a.employmentType().equalsIgnoreCase("self-employed"))
            return "REJECT: employment";
        if (a.existingLoans() > 2 || a.existingLoans() < 0) return "REJECT: loan limit";
        Offer offer = offerFor(a.creditScore());
        return "APPROVED: " + offer.product() + " @ " + offer.annualRate() + "%";
    }

    public static void main(String[] args) {
        var applicants = List.of(
            new Applicant("Asha", 28, 60000, 15000, 790, "Salaried", 1),
            new Applicant("Bala", 19, 50000, 10000, 760, "Salaried", 0),
            new Applicant("Charan", 42, 90000, 20000, 820, "Self-employed", 2),
            new Applicant("Divya", 35, 40000, 19000, 710, "Salaried", 1),
            new Applicant("Eshan", 51, 75000, 20000, 680, "Salaried", 0),
            new Applicant("Farah", 30, 0, 0, 780, "Salaried", 0),
            new Applicant("Gokul", 61, 80000, 10000, 800, "Salaried", 0),
            new Applicant("Hari", 26, 55000, 10000, 640, "Salaried", 0),
            new Applicant("Isha", 33, 70000, 15000, 735, "Contract", 0),
            new Applicant("Jai", 45, 100000, 25000, 805, "Self-employed", 3)
        );

        int approvals = 0;
        System.out.printf("%-10s %-8s %-22s%n", "APPLICANT", "AGE", "DECISION");
        for (var a : applicants) {
            if (a.name() == null || a.name().isBlank()) continue; // invalid record
            String decision = decide(a);
            System.out.printf("%-10s %-8d %-22s%n", a.name(), a.age(), decision);
            if (decision.startsWith("APPROVED")) {
                approvals++;
                if (approvals == 3) {
                    System.out.println("Daily approval limit reached.");
                    break;
                }
            }
        }
    }
}
