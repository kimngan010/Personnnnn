
package OOP_Person;
import java.util.Scanner;
public class Teacher extends Person{
    private double numberOfClass;
    private double baseSalary;

    public Teacher() {
    }

    public Teacher(double numberOfClass, double baseSalary) {
        this.numberOfClass = numberOfClass;
        this.baseSalary = baseSalary;
    }

    public Teacher(double numberOfClass, double baseSalary, String id, String name, int yearOfBriths) {
        super(id, name, yearOfBriths);
        this.numberOfClass = numberOfClass;
        this.baseSalary = baseSalary;
    }

    public double getNumberOfClass() {
        return numberOfClass;
    }

    public void setNumberOfClass(double numberOfClass) {
        this.numberOfClass = numberOfClass;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    
    Scanner sc = new Scanner (System.in);
    
    @Override
    public void addPerson(){
        System.out.println("number: ");
        setNumberOfClass(sc.nextDouble());
        System.out.println("salary: ");
        setBaseSalary(sc.nextDouble());
    }
    
    @Override
    public void updatePerson(){
        System.out.println("number: ");
        setNumberOfClass(sc.nextDouble());
        System.out.println("salary: ");
        setBaseSalary(sc.nextDouble());
    }
    
    @Override 
    public void displayDetails(){
        System.out.println("number: " + getNumberOfClass() + ", salary: " + getBaseSalary());
    }
    
}