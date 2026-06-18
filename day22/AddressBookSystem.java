package day22;

import java.util.*;

public class AddressBookSystem {

    private HashMap<String, AddressBook> addressBooks = new HashMap<>();

    public void addAddressBook(String name) {

        if (addressBooks.containsKey(name)) {
            System.out.println("Address Book already exists!");
            return;
        }

        addressBooks.put(name, new AddressBook());
        System.out.println("Address Book Created Successfully!");
    }
    public void searchByCity(String city) {

        boolean found = false;

        for (String bookName : addressBooks.keySet()) {

            AddressBook book = addressBooks.get(bookName);

            for (Contact contact : book.contacts) {

                if (contact.getCity().equalsIgnoreCase(city)) {

                    System.out.println("\nAddress Book : " + bookName);
                    System.out.println(contact);

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No Person Found in City : " + city);
        }
    }
    public void searchByState(String state) {

        boolean found = false;

        for (String bookName : addressBooks.keySet()) {

            AddressBook book = addressBooks.get(bookName);

            for (Contact contact : book.contacts) {

                if (contact.getState().equalsIgnoreCase(state)) {

                    System.out.println("\nAddress Book : " + bookName);
                    System.out.println(contact);

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No Person Found in State : " + state);
        }
    }

    public AddressBook getAddressBook(String name) {
        return addressBooks.get(name);
    }

    public void displayAddressBooks() {

        if (addressBooks.isEmpty()) {
            System.out.println("No Address Books Found!");
            return;
        }

        System.out.println("Available Address Books:");

        for (String name : addressBooks.keySet()) {
            System.out.println(name);
        }
    }
}