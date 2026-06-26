package day22;

import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {

    Scanner sc = new Scanner(System.in);
    ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public Contact findContact(String name) {
        for (Contact contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(name)) {
                return contact;
            }
        }
        return null;
    }

    public void add() {

        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        if (isDuplicate(firstName, lastName)) {
            System.out.println("Duplicate Contact Found!");
            return;
        }

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        System.out.print("Enter State: ");
        String state = sc.nextLine();

        System.out.print("Enter Zip: ");
        String zip = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        Contact contact = new Contact(
                firstName, lastName,
                address, city, state,
                zip, phone, email);

        contacts.add(contact);

        System.out.println("Contact Added Successfully!");
    }

    public void editContact(String name) {

        Contact contact = findContact(name);

        if (contact == null) {
            System.out.println("Contact Not Found!");
            return;
        }

        System.out.print("Enter New Address: ");
        contact.setAddress(sc.nextLine());

        System.out.print("Enter New City: ");
        contact.setCity(sc.nextLine());

        System.out.print("Enter New State: ");
        contact.setState(sc.nextLine());

        System.out.print("Enter New Zip: ");
        contact.setZipCode(sc.nextLine());

        System.out.print("Enter New Phone Number: ");
        contact.setPhoneNumber(sc.nextLine());

        System.out.print("Enter New Email: ");
        contact.setEmail(sc.nextLine());

        System.out.println("Contact Updated Successfully!");
    }

    public void deleteContact(String name) {

        Contact contact = findContact(name);

        if (contact == null) {
            System.out.println("Contact Not Found!");
            return;
        }

        contacts.remove(contact);
        System.out.println("Contact Deleted Successfully!");
    }
    public boolean isDuplicate(String firstName, String lastName) {

        for (Contact contact : contacts) {

            if (contact.getFirstName().equalsIgnoreCase(firstName)
                    && contact.getLastName().equalsIgnoreCase(lastName)) {
                return true;
            }
        }

        return false;
    }

    public void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No Contacts Found!");
            return;
        }

        for (Contact contact : contacts) {
            System.out.println(contact);
            System.out.println("---------------------");
        }
    }
}