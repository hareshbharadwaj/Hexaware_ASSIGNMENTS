# Hexaware Java Track – Day 12
## Arrays, Enums and Object-Oriented Programming

Contains runnable solutions for all three sets in the Day 12 brief.

- **Set 1 – Insurance Policy Hierarchy:** PolicyStatus enum; abstract Policy; Motor, Health, Travel and Home policies; eight policies in one polymorphic array loop; regional 2D and jagged branch arrays with totals; HomePolicy demonstrates the Open/Closed Principle.
- **Set 2 – Vehicle Rental System:** VehicleType enum with daily rates; abstract Vehicle; Car, Bike and Van with distinct late fees; registration validation; Rental composes Vehicle and Customer; Insurable implemented by Car and Van; RentalService, BillingService and ReceiptPrinter separate responsibilities instead of a God class.
- **Set 3 – Hospital Billing Model:** VisitType enum; abstract Visit; OutPatientVisit, InPatientVisit and EmergencyVisit; immutable visit ID; Patient and Doctor composition; overloaded calculateBill() methods; polymorphic array loop; department-wise monthly 2D totals.

### Compile and run
Requires Java 17 or later:
```bash
javac InsurancePolicyHierarchy.java VehicleRentalSystem.java HospitalBillingModel.java
java InsurancePolicyHierarchy
java VehicleRentalSystem
java HospitalBillingModel
```

### Assumptions
The assignment brief does not specify exact premium formulas, vehicle rates/late fees, hospital charges, tax or collection amounts. Values in the programs are illustrative so the examples are executable; replace them if the trainer supplied prescribed rules. Demonstration values: car/bike/van daily rates ₹2,500/₹800/₹4,000; late fees ₹500/₹150/₹800 per day; hospital tax 5%. These are not Hexaware-published rates.

### Deliverables
Three Java source files, sample output and Mermaid class diagrams are included.
