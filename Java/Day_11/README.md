# Hexaware Java Track – Day 11
## JDK 25 LTS: Introduction and Control Statements

This folder contains source-code solutions for all three assignment sets in the Day 11 brief:

1. **Loan Eligibility Engine** – six eligibility checks, guarded switch expression for credit-score offers, applicant loop, continue/break flow, formatted decision table and edge cases.
2. **Utility Billing Calculator** – progressive four-slab billing, switch expression for consumer category, surcharge/rebate, 12-month statement, do-while meter-reading loop and primitive-casting demonstrations.
3. **Insurance Premium Bands** – BMI classification/loading, guarded pattern-matching switch, premium calculation, enhanced for loop with labelled break and stack/heap explanation.

## Files

- `LoanEligibilityEngine.java`
- `UtilityBillingCalculator.java`
- `InsurancePremiumBands.java`

## Compile and run

These files use Java 25 language features. From this folder:

```bash
javac -d out LoanEligibilityEngine.java UtilityBillingCalculator.java InsurancePremiumBands.java
java -cp out day11.LoanEligibilityEngine
java -cp out day11.UtilityBillingCalculator
java -cp out day11.InsurancePremiumBands
```

## Assumptions

The assignment brief does not prescribe exact loan income-to-EMI thresholds, credit-score interest-rate bands, utility slab rates/fixed charges, or insurance premium amounts/loading percentages. To make the programs executable, this solution uses explicit illustrative assumptions in the source:

- Loan: EMI/income <= 40%; credit score >= 650; maximum two existing loans; age 21–60; accepted employment types are salaried and self-employed. Three approvals is the demonstration daily limit.
- Utility: progressive rates are 1.50, 2.50, 4.00 and 6.00 per unit; fixed charges are 50, 150 and 300 for domestic, commercial and industrial; late surcharge 2%; online rebate 1%.
- Insurance: BMI loadings are 10%, 0%, 10% and 20% across the implemented BMI bands; smoker loading is 15%; base premiums vary by age band and policy term as shown in the switch expression.

These are demonstration values, not values specified by Hexaware. Adjust them if your trainer supplied a separate rate/threshold sheet.

## Assignment coverage

The three source files provide runnable console demonstrations. Test boundary values and adapt the sample applicant/customer data to any additional test cases required by your trainer.
