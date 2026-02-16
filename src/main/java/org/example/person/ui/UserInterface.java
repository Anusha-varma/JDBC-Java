package org.example.ui;

import org.example.dao.PersonDao;
import org.example.dao.PersonDaoImpl;
import org.example.entity.Person;

import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int choice;
        do{
            System.out.println("\nEnter your choice: \n1. Add Person \n2. View All People \n3. Find Person By Id \n4. Delete person by Id \n5. Update person by Id \n6. Sort by fname \n7. Person Exists by ID \n8. Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter first name:");
                    String fname = sc.next();
                    System.out.println("Enter last name:");
                    String lname = sc.next();
                    PersonDao p = new PersonDaoImpl();
                    p.addPerson(new Person(fname, lname));
                    break;
                case 2:
                    PersonDao p1 = new PersonDaoImpl();
                    System.out.println("All people:\n");
                    for (Person person : p1.findAll()) {
                        System.out.println(person.getId() + " " + person.getFname() + " " + person.getLname());
                    }
                    break;
                case 3:
                    System.out.println("Enter id to find:");
                    int id = sc.nextInt();
                    PersonDao p2 = new PersonDaoImpl();
                    p2.findPersonById(id);
                    break;
                case 4:
                    System.out.println("Enter id to delete:");
                    int id1 = sc.nextInt();
                    PersonDao p3 = new PersonDaoImpl();
                    p3.deletePersonById(id1);
                    break;
                case 5:
                    System.out.println("Enter id to update:");
                    int id2 = sc.nextInt();
                    System.out.println("Enter new first name:");
                    String fname1 = sc.next();
                    PersonDao p4 = new PersonDaoImpl();
                    p4.updatePersonById(id2, fname1);
                    break;
                case 6:
                    PersonDao p5 = new PersonDaoImpl();
                    p5.sortByFname();
                    break;
                case 7:
                    System.out.println("Enter id to check existence:");
                    int id3 = sc.nextInt();
                    PersonDao p6 = new PersonDaoImpl();
                    boolean exists = p6.existsById(id3);
                    if (exists) {
                        System.out.println(true);
                    } else {
                        System.out.println(false);
                    }
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }while(choice!=8);
    }
}
