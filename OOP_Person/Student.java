
package OOP_Person;
import java.util.Scanner;
public class Student extends Person {
    private double gpa; 
    private double tuitionFee;

    public Student() {
    }

    public Student(double gpa, double tuitionFee) {
        this.gpa = gpa;
        this.tuitionFee = tuitionFee;
    }

    public Student(double gpa, double tuitionFee, String id, String name, int yearOfBriths) {
        super(id, name, yearOfBriths);
        this.gpa = gpa;
        this.tuitionFee = tuitionFee;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    Scanner sc = new Scanner (System.in);
    
    @Override
    public void addPerson(){
        System.out.println("gpa: ");
        setGpa(sc.nextDouble());
        System.out.println("tuitionFee: ");
        setTuitionFee(sc.nextDouble());
    }
    
    @Override 
    public void updatePerson(){
        System.out.println("gpa: ");
        setGpa(sc.nextDouble());
        System.out.println("tuitionFee: ");
        setTuitionFee(sc.nextDouble());
    }
    
    @Override 
    public void displayDetails (){
        System.out.println("gpa: " + getGpa() + ", tuitionFee: " + getTuitionFee());
    }
    
}