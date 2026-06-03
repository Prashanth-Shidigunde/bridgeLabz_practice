package day9;
/* Start with Displaying Welcome to Address Book Program in Address Book Main class onSTART Master Branch
 * UC -1 :Ability to create a Contacts in Address Book with first and last names, address, city, state, zip, phone number andemail...
 * 
 * 
 * */

import java.util.*;
class Contact {

    String firstName;
    String lastName;
    String address;
    String city;
    String state;
    String zip;
    String phoneNumber;
    String email;

    public void displayContact() {
        System.out.println("--------------------------------");
        System.out.println("First Name : " + firstName);
        System.out.println("Last Name  : " + lastName);
        System.out.println("Address    : " + address);
        System.out.println("City       : " + city);
        System.out.println("State      : " + state);
        System.out.println("Zip        : " + zip);
        System.out.println("Phone No   : " + phoneNumber);
        System.out.println("Email      : " + email);
    }
}

public class AddressBook {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Address Book Program");
        System.out.print("Enter Number of Contacts: ");
        int n = sc.nextInt();
        sc.nextLine();
        Contact[] contacts = new Contact[n];

        // UC2 - Add Contacts
        for (int i = 0; i < n; i++) {

            contacts[i] = new Contact();

            System.out.println("\nEnter Contact " + (i + 1) + " Details");

            System.out.print("First Name : ");
            contacts[i].firstName = sc.nextLine();

            System.out.print("Last Name : ");
            contacts[i].lastName = sc.nextLine();

            System.out.print("Address : ");
            contacts[i].address = sc.nextLine();

            System.out.print("City : ");
            contacts[i].city = sc.nextLine();

            System.out.print("State : ");
            contacts[i].state = sc.nextLine();

            System.out.print("Zip : ");
            contacts[i].zip = sc.nextLine();

            System.out.print("Phone Number : ");
            contacts[i].phoneNumber = sc.nextLine();

            System.out.print("Email : ");
            contacts[i].email = sc.nextLine();
        }
        // Display All Contacts
        System.out.println("\n===== ALL CONTACTS =====");
        for (Contact contact : contacts) {
            if (contact != null) {
                contact.displayContact();
            }
        }
        // Menu
        System.out.println("\n1. Edit Contact");
        System.out.println("2. Delete Contact");
        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1:
                System.out.print("Enter First Name to Edit: ");
                String editName = sc.nextLine();
                boolean found = false;
                for (Contact contact : contacts) {

                    if (contact != null &&
                            contact.firstName.equalsIgnoreCase(editName)) {

                        found = true;

                        System.out.println("Contact Found!");

                        System.out.print("New Address : ");
                        contact.address = sc.nextLine();

                        System.out.print("New City : ");
                        contact.city = sc.nextLine();

                        System.out.print("New State : ");
                        contact.state = sc.nextLine();

                        System.out.print("New Zip : ");
                        contact.zip = sc.nextLine();

                        System.out.print("New Phone Number : ");
                        contact.phoneNumber = sc.nextLine();

                        System.out.print("New Email : ");
                        contact.email = sc.nextLine();

                        System.out.println("Contact Updated Successfully!");
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Contact Not Found!");
                }

                break;

            case 2:

                System.out.print("Enter First Name to Delete: ");
                String deleteName = sc.nextLine();

                boolean deleted = false;

                for (int i = 0; i < contacts.length; i++) {

                    if (contacts[i] != null &&
                            contacts[i].firstName.equalsIgnoreCase(deleteName)) {

                        contacts[i] = null;

                        deleted = true;
                        System.out.println("Contact Deleted Successfully!");
                        break;
                    }
                }

                if (!deleted) {
                    System.out.println("Contact Not Found!");
                }

                break;

            default:
                System.out.println("Invalid Choice!");
        }

        // Final Display
        System.out.println("\n===== REMAINING CONTACTS =====");

        for (Contact contact : contacts) {

            if (contact != null) {
                contact.displayContact();
            }
        }

        sc.close();
    }
}