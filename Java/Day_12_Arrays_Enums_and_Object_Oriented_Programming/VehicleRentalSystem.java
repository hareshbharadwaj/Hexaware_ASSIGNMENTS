enum VehicleType { CAR(2500), BIKE(800), VAN(4000); final double rate; VehicleType(double r){rate=r;} }
interface Insurable { double insurancePremium(); }
abstract class Vehicle {
 private final String registration; private final VehicleType type;
 Vehicle(String r,VehicleType t){if(r==null||!r.matches("[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}"))throw new IllegalArgumentException("Invalid registration");registration=r;type=t;}
 String registration(){return registration;} VehicleType type(){return type;} double dailyRate(){return type.rate;} abstract double lateFee(int days);
}
class Car extends Vehicle implements Insurable { Car(String r){super(r,VehicleType.CAR);} double lateFee(int d){return Math.max(0,d)*500;} public double insurancePremium(){return 1200;} }
class Bike extends Vehicle { Bike(String r){super(r,VehicleType.BIKE);} double lateFee(int d){return Math.max(0,d)*150;} }
class Van extends Vehicle implements Insurable { Van(String r){super(r,VehicleType.VAN);} double lateFee(int d){return Math.max(0,d)*800;} public double insurancePremium(){return 2000;} }
class Customer { private final String name; Customer(String n){if(n==null||n.isBlank())throw new IllegalArgumentException();name=n;} String name(){return name;} }
class Rental { private final Vehicle vehicle; private final Customer customer; private final int days,lateDays;
 Rental(Vehicle v,Customer c,int d,int l){if(v==null||c==null||d<=0||l<0)throw new IllegalArgumentException("Invalid rental");vehicle=v;customer=c;days=d;lateDays=l;}
 double amount(){return vehicle.dailyRate()*days+vehicle.lateFee(lateDays);} Vehicle vehicle(){return vehicle;} Customer customer(){return customer;} int days(){return days;}
}
class RentalService { Rental create(Vehicle v,Customer c,int days,int late){return new Rental(v,c,days,late);} }
class BillingService { double total(Rental r){return r.amount();} }
class ReceiptPrinter { void print(Rental r,double total){System.out.printf("%s | %s %s | %d days | Total Rs. %.2f%n",r.customer().name(),r.vehicle().type(),r.vehicle().registration(),r.days(),total);} }
public class VehicleRentalSystem {
 public static void main(String[] args){
  RentalService rs=new RentalService(); BillingService bs=new BillingService(); ReceiptPrinter printer=new ReceiptPrinter(); Customer c=new Customer("Arun");
  Vehicle[] vehicles={new Car("TN09AB1234"),new Bike("TN10C5678"),new Van("TN22DE4321")};
  for(Vehicle v:vehicles){Rental r=rs.create(v,c,3,1);printer.print(r,bs.total(r));if(v instanceof Insurable)System.out.printf("Insurance: Rs. %.2f%n",((Insurable)v).insurancePremium());}
 }
}