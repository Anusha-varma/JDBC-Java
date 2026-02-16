package org.example.phone.ui;

import org.example.phone.dao.PhoneDao;
import org.example.phone.dao.PhoneDaoImpl;
import org.example.phone.entity.Phone;

import java.util.List;
import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        PhoneDao p=new PhoneDaoImpl();
            int choice;
        do{System.out.println("-----------------------------------------------");
            System.out.println("1. Add Phone \n2. Delete Phone By id \n3. Display All Phones \n4.Sort by brand \n5.sort by brand desc \n6. sort by releaseDate \n7. sort by ReleaseDate desc \n8. Filter By Brand \n9.exit");
            choice=sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter name,brand, price of phone and release date");
                    String name = sc.next();
                    String brand = sc.next();
                    double price = sc.nextDouble();
                    String releaseDate=sc.next();
                    p.addPhone(new Phone(name, brand, price,releaseDate));
                    break;
                case 2:
                    System.out.println("Enter id to delete");
                    int id=sc.nextInt();
                    p.deletePhoneById(id);
                    break;
                case 3:
                    System.out.println("All phones:");
                    printList(p.findAll());
                    break;
                case 4:
                    System.out.println("Phones sorted by brand:");
                    printList(p.sortByBrandAsc());
                    break;
                case 5:
                    System.out.println("Phones sorted by brand desc:");
                    printList(p.sortByBrandDesc());
                    break;
                case 6:
                    System.out.println("Phones sorted by release date:");
                    printList(p.sortPhonesByReleaseDateAsc());
                    break;
                case 7:
                    System.out.println("Phones sorted by release date desc:");
                    printList(p.sortPhonesByReleaseDateDesc());
                    break;
                case 8:
                    System.out.println("Enter brand to filter");
                    String brand1=sc.next();
                    printList(p.findByBrand(brand1));
                    break;
                case 9:
                    System.out.println("Exiting...");
                    break;
            }
        }while(choice!=9);

    }

    private static void printList(List<Phone> phones) {
        phones.stream()
                .forEach(phone -> System.out.println(phone.getId()+" "+phone.getName()+" "+phone.getBrand()+" "+phone.getPrice()+" "+phone.getRelease_date()));

    }
}
