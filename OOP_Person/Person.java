package OOP_Person;

import java.util.Scanner;

public abstract class Person implements IPerson {

    private String id;
    private String name;
    private int yearOfBriths;

    public Person() {
    }

    public Person(String id, String name, int yearOfBriths) {
        this.id = id;
        this.name = name;
        this.yearOfBriths = yearOfBriths;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYearOfBriths() {
        return yearOfBriths;
    }

    public void setYearOfBriths(int yearOfBriths) {
        this.yearOfBriths = yearOfBriths;
    }

    Scanner sc = new Scanner(System.in);

    @Override
    public void addPerson() {
        System.out.println("id: ");
        setId(sc.nextLine());
        System.out.println("name: ");
        setName(sc.nextLine());
        System.out.println("year: ");
        setYearOfBriths(sc.nextInt());
    }
    @Override
    public void updatePerson(){
        System.out.println("name: ");
        setName(sc.nextLine());
        System.out.println("year: ");
        setYearOfBriths(sc.nextInt());
    }
    
    @Override 
    
    public void displayDetails(){
        System.out.println("id: " + getId() + ", name: " + getName() + ",year: " + getYearOfBriths());
    }
}
