package day24;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class AddressBook {

    private Scanner sc = new Scanner(System.in);
    private List<Contact> contacts = new ArrayList<>();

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

        System.out.print("Enter Zip Code: ");
        String zipCode = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phoneNumber = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        Contact contact = new Contact(
                firstName,
                lastName,
                address,
                city,
                state,
                zipCode,
                phoneNumber,
                email
        );

        contacts.add(contact);

        System.out.println("Contact Added Successfully!");
    }

    public boolean isDuplicate(String firstName, String lastName) {

        return contacts.stream()
                .anyMatch(contact ->
                        contact.getFirstName().equalsIgnoreCase(firstName)
                                && contact.getLastName().equalsIgnoreCase(lastName));
    }

    public Contact findContact(String firstName) {

        return contacts.stream()
                .filter(contact ->
                        contact.getFirstName().equalsIgnoreCase(firstName))
                .findFirst()
                .orElse(null);
    }

    public void editContact(String firstName) {

        Contact contact = findContact(firstName);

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

        System.out.print("Enter New Zip Code: ");
        contact.setZipCode(sc.nextLine());

        System.out.print("Enter New Phone Number: ");
        contact.setPhoneNumber(sc.nextLine());

        System.out.print("Enter New Email: ");
        contact.setEmail(sc.nextLine());

        System.out.println("Contact Updated Successfully!");
    }

    public void deleteContact(String firstName) {

        Contact contact = findContact(firstName);

        if (contact == null) {
            System.out.println("Contact Not Found!");
            return;
        }

        contacts.remove(contact);

        System.out.println("Contact Deleted Successfully!");
    }

    public void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No Contacts Found!");
            return;
        }

        contacts.forEach(contact -> {
            System.out.println(contact);
            System.out.println("----------------------------------");
        });
    }

    public void sortByName() {

        contacts.stream()
                .sorted(
                        Comparator.comparing(
                                Contact::getFirstName,
                                String.CASE_INSENSITIVE_ORDER)
                                .thenComparing(
                                        Contact::getLastName,
                                        String.CASE_INSENSITIVE_ORDER)
                )
                .forEach(System.out::println);
    }

    public void sortByCity() {

        contacts.stream()
                .sorted(
                        Comparator.comparing(
                                Contact::getCity,
                                String.CASE_INSENSITIVE_ORDER)
                )
                .forEach(System.out::println);
    }

    public void sortByState() {

        contacts.stream()
                .sorted(
                        Comparator.comparing(
                                Contact::getState,
                                String.CASE_INSENSITIVE_ORDER)
                )
                .forEach(System.out::println);
    }

    public List<Contact> getContacts() {
        return contacts;
    }
}