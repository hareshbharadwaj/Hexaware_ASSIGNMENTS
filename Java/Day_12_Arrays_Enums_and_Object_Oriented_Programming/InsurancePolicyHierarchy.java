import java.util.Arrays;
enum PolicyStatus { DRAFT, ACTIVE, LAPSED, CANCELLED }
abstract class Policy {
 private final String number; private final PolicyStatus status;
 Policy(String n, PolicyStatus s) { if(n==null || !n.matches("POL-[A-Z0-9]{4,10}")) throw new IllegalArgumentException("Invalid policy number"); number=n; status=s; }
 abstract double calculatePremium();
 void report(){System.out.printf("%-13s %-10s %-10s Rs. %.2f%n",getClass().getSimpleName(),number,status,calculatePremium());}
}
class MotorPolicy extends Policy { double value,rate; MotorPolicy(String n,PolicyStatus s,double v,double r){super(n,s);value=v;rate=r;} double calculatePremium(){return value*rate;} }
class HealthPolicy extends Policy { int age,members; HealthPolicy(String n,PolicyStatus s,int a,int m){super(n,s);age=a;members=m;} double calculatePremium(){return (5000+age*120)*members;} }
class TravelPolicy extends Policy { int days; double cover; TravelPolicy(String n,PolicyStatus s,int d,double c){super(n,s);days=d;cover=c;} double calculatePremium(){return days*90+cover*.001;} }
// Extension without modifying the existing hierarchy: Open/Closed Principle.
class HomePolicy extends Policy { double value; HomePolicy(String n,PolicyStatus s,double v){super(n,s);value=v;} double calculatePremium(){return value*.0015;} }
public class InsurancePolicyHierarchy {
 public static void main(String[] args){
  Policy[] p={new MotorPolicy("POL-M001",PolicyStatus.ACTIVE,800000,.025),new HealthPolicy("POL-H001",PolicyStatus.ACTIVE,28,1),new TravelPolicy("POL-T001",PolicyStatus.ACTIVE,12,500000),new MotorPolicy("POL-M002",PolicyStatus.LAPSED,600000,.02),new HealthPolicy("POL-H002",PolicyStatus.DRAFT,42,2),new TravelPolicy("POL-T002",PolicyStatus.ACTIVE,7,300000),new MotorPolicy("POL-M003",PolicyStatus.CANCELLED,950000,.018),new HomePolicy("POL-HM01",PolicyStatus.ACTIVE,5000000)};
  System.out.println("INSURANCE POLICY PREMIUM REPORT"); for(Policy x:p)x.report();
  double[][] months={{120000,135000,142000},{98000,105000,110000},{150000,148000,160000}}; String[] regions={"North","South","West"};
  System.out.println("\nMONTHLY COLLECTION BY REGION"); for(int i=0;i<months.length;i++)System.out.printf("%s: Rs. %.2f%n",regions[i],Arrays.stream(months[i]).sum());
  double[][] branches={{42000,38000},{25000,31000,29000},{51000}};
  System.out.println("JAGGED BRANCH TOTALS"); for(int i=0;i<branches.length;i++)System.out.printf("%s (%d branches): Rs. %.2f%n",regions[i],branches[i].length,Arrays.stream(branches[i]).sum());
 }
}