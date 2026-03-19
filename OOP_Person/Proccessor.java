package OOP_Person;

import java.util.Scanner;

public class Proccessor {

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        PersonList personList = new PersonList() ;
        while (true){
            System.out.println("""
                               0. Exit
                               1. Add new person
                               2. Update person by ID
                               3. Delete person by ID
                               4. Find person by ID
                               5. Display all persons
                               Choose an option:
                               """);
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {

                case 1 -> {
                    System.out.println("Choose person type: \n1. Student \n2. Teacher");
                    int type = sc.nextInt();
                    sc.nextLine();

                    switch (type) {
                        case 1 -> {
                            Student st = new Student();
                            personList.addPerson(st);
                        }
                        case 2 -> {
                            Teacher tc = new Teacher();
                            personList.addPerson(tc);
                        }
                        default ->
                            System.out.println("Invalid option.");
                    }
                }

                case 2 -> {
                    System.out.print("Enter person ID to update: ");
                    String updateId = sc.nextLine();
                    personList.updatePerson(updateId);
                }

                case 3 -> {
                    System.out.print("Enter person ID to delete: ");
                    String deleteId = sc.nextLine();
                    personList.deletePersonById(deleteId);
                }

               case 4 ->{
                    sc.nextLine();
                    System.out.print("Enter id to delete: ");
                    String id1 = sc.nextLine();
                    personList.deletePersonById(id1);
                    System.out.println("Success");
                    break;
               }
                case 5 ->
                    personList.displayAllPerson();

                case 0 -> {
                    System.out.println("Exit");
                    sc.close();
                    return;
                }

                default ->
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
