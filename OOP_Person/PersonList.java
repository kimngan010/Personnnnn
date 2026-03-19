
package OOP_Person;
import java.util.ArrayList;
public class PersonList {
    ArrayList<Person> personList = new ArrayList<>();
    public void addPerson (Person person){
        personList.add(person);
    }
    
    public void updatePerson(String id){
        for(int i =0; i< personList.size(); i++){
            if(personList.get(i).getId().equals(id)){
                personList.get(i).updatePerson();
            }
        }
        System.out.println("Not found id: " + id);
    }
    
    public void detelePerson(String id){
        if(personList.isEmpty()){
            System.out.println("0 room");
            return;
        }
        for(int i =0; i< personList.size(); i++){
            if(personList.get(i).getId().equals(id)){
                personList.get(i).updatePerson();
            }
        }
        System.out.println("Not found id: " + id);
    }
    
    public void findPersonById(String id){
        for(int i = 0; i< personList.size(); i++){
            if(personList.get(i).getId().equals(id)){
                personList.get(i).updatePerson();
            }
        }
        System.out.println("Not found id: " + id);
    }
    
    public void displayAllPerson(){
        for (Person person : personList ){
            person.displayDetails();
        }
    }
    
    public void deletePersonById(String id){
        if(personList.isEmpty()){
            System.out.println("0 person ");
            return ;
        }
        for (int i =0; i< personList.size(); i++){
            if(personList.get(i).getId().equals(id)){
                personList.remove(i);
            }
        }
    }

   
}