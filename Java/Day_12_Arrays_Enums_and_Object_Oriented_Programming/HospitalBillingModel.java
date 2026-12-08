enum VisitType { OUTPATIENT, INPATIENT, EMERGENCY }
class Patient { private final String id,name; Patient(String i,String n){id=i;name=n;} String name(){return name;} }
class Doctor { private final String name,department; Doctor(String n,String d){name=n;department=d;} String department(){return department;} }
abstract class Visit {
 private final String visitId; private final VisitType type; private final Patient patient; private final Doctor doctor;
 Visit(String id,VisitType t,Patient p,Doctor d){if(id==null||id.isBlank())throw new IllegalArgumentException("Visit ID required");visitId=id;type=t;patient=p;doctor=d;}
 String id(){return visitId;} VisitType type(){return type;} Patient patient(){return patient;} Doctor doctor(){return doctor;}
 abstract double calculateBill(); double calculateBill(boolean includeTax){double b=calculateBill();return includeTax?b*1.05:b;}
}
class OutPatientVisit extends Visit { double fee; OutPatientVisit(String id,Patient p,Doctor d,double f){super(id,VisitType.OUTPATIENT,p,d);fee=f;} double calculateBill(){return fee+300;} }
class InPatientVisit extends Visit { int days; double perDay; InPatientVisit(String id,Patient p,Doctor d,int days,double rate){super(id,VisitType.INPATIENT,p,d);this.days=days;perDay=rate;} double calculateBill(){return days*perDay+1500;} }
class EmergencyVisit extends Visit { double charge; EmergencyVisit(String id,Patient p,Doctor d,double c){super(id,VisitType.EMERGENCY,p,d);charge=c;} double calculateBill(){return charge+2500;} }
public class HospitalBillingModel {
 public static void main(String[] args){
  Doctor cardio=new Doctor("Dr. Meera","Cardiology"),general=new Doctor("Dr. Kiran","General");
  Patient a=new Patient("P101","Anita"),b=new Patient("P102","Bala"),c=new Patient("P103","Charan");
  Visit[] visits={new OutPatientVisit("V001",a,general,700),new InPatientVisit("V002",b,cardio,3,2500),new EmergencyVisit("V003",c,general,4200),new OutPatientVisit("V004",b,cardio,900)};
  System.out.println("HOSPITAL BILL SUMMARY");for(Visit v:visits)System.out.printf("%s %-10s %-8s %-12s Rs. %.2f | with tax Rs. %.2f%n",v.id(),v.type(),v.patient().name(),v.doctor().department(),v.calculateBill(),v.calculateBill(true));
  double[][] totals={{18000,19500,21000},{12000,13500,14000}};String[] departments={"Cardiology","General"};
  System.out.println("DEPARTMENT MONTHLY TOTALS");for(int i=0;i<totals.length;i++){double sum=0;for(double x:totals[i])sum+=x;System.out.printf("%s: Rs. %.2f%n",departments[i],sum);}
 }
}