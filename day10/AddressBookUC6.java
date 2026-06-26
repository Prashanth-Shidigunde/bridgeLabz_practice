package day10;

import java.util.ArrayList;
import java.util.Scanner;

// Contact Class
class Contact {

    String firstName;
    String lastName;
    String address;
    String city;
    String state;
    String zip;
    String phoneNumber;
    String email;

    public Contact(String firstName, String lastName, String address,
                   String city, String state, String zip,
                   String phoneNumber, String email) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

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

// Address Book Class
class AddressBook {

    String bookName;
    ArrayList<Contact> contacts = new ArrayList<>();

    public AddressBook(String bookName) {
        this.bookName = bookName;
    }

    public void addContact(Scanner sc) {

        System.out.println("Enter First Name:");
        String first = sc.next();

        System.out.println("Enter Last Name:");
        String last = sc.next();

        System.out.println("Enter Address:");
        String address = sc.next();

        System.out.println("Enter City:");
        String city = sc.next();

        System.out.println("Enter State:");
        String state = sc.next();

        System.out.println("Enter Zip:");
        String zip = sc.next();

        System.out.println("Enter Phone Number:");
        String phone = sc.next();

        System.out.println("Enter Email:");
        String email = sc.next();

        contacts.add(new Contact(
                first,
                last,
                address,
                city,
                state,
                zip,
                phone,
                email));

        System.out.println("Contact Added Successfully");
    }

    public void editContact(String lastName, Scanner sc) {

        for (Contact contact : contacts) {

            if (contact.lastName.equalsIgnoreCase(lastName)) {

                System.out.println("Enter New Details");

                System.out.print("First Name : ");
                contact.firstName = sc.next();

                System.out.print("Last Name : ");
                contact.lastName = sc.next();

                System.out.print("Address : ");
                contact.address = sc.next();

                System.out.print("City : ");
                contact.city = sc.next();

                System.out.print("State : ");
                contact.state = sc.next();

                System.out.print("Zip : ");
                contact.zip = sc.next();

                System.out.print("Phone Number : ");
                contact.phoneNumber = sc.next();

                System.out.print("Email : ");
                contact.email = sc.next();

                System.out.println("Contact Updated Successfully");
                return;
            }
        }

        System.out.println("Contact Not Found");
    }

    public void deleteContact(String lastName) {

        for (int i = 0; i < contacts.size(); i++) {

            if (contacts.get(i).lastName.equalsIgnoreCase(lastName)) {

                contacts.remove(i);
                System.out.println("Contact Deleted Successfully");
                return;
            }
        }

        System.out.println("Contact Not Found");
    }

    public void displayContacts() {

        if (contacts.isEmpty()) {

            System.out.println("No Contacts Available");
            return;
        }

        for (Contact contact : contacts) {
            contact.displayContact();
        }
    }
}

// Main Class
public class AddressBookUC6 {

    public static AddressBook findBook(
            ArrayList<AddressBook> books,
            String bookName) {

        for (AddressBook book : books) {

            if (book.bookName.equalsIgnoreCase(bookName)) {
                return book;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<AddressBook> books = new ArrayList<>();

        boolean check = true;

        System.out.println(
                "========== Welcome to Address Book Program ==========");

        while (check) {

            System.out.println("\n1. Create Address Book");
            System.out.println("2. Add Contact");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display Contacts");
            System.out.println("6. Display Address Books");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Address Book Name : ");
                    String bookName = sc.next();

                    if (findBook(books, bookName) != null) {

                        System.out.println(
                                "Address Book Already Exists");
                    } else {

                        books.add(new AddressBook(bookName));
                        System.out.println(
                                "Address Book Created Successfully");
                    }
                    break;

                case 2:

                    System.out.print(
                            "Enter Address Book Name : ");
                    String addBook = sc.next();

                    AddressBook book = findBook(
                            books, addBook);

                    if (book != null) {

                        book.addContact(sc);

                    } else {

                        System.out.println(
                                "Address Book Not Found");
                    }
                    break;

                case 3:

                    System.out.print(
                            "Enter Address Book Name : ");
                    String editBook = sc.next();

                    AddressBook book1 = findBook(
                            books, editBook);

                    if (book1 != null) {

                        System.out.print(
                                "Enter Last Name To Edit : ");
                        String lastName = sc.next();

                        book1.editContact(lastName, sc);

                    } else {

                        System.out.println(
                                "Address Book Not Found");
                    }
                    break;

                case 4:

                    System.out.print(
                            "Enter Address Book Name : ");
                    String deleteBook = sc.next();

                    AddressBook book2 = findBook(
                            books, deleteBook);

                    if (book2 != null) {

                        System.out.print(
                                "Enter Last Name To Delete : ");
                        String lastName = sc.next();

                        book2.deleteContact(lastName);

                    } else {

                        System.out.println(
                                "Address Book Not Found");
                    }
                    break;

                case 5:

                    System.out.print(
                            "Enter Address Book Name : ");
                    String displayBook = sc.next();

                    AddressBook book3 = findBook(
                            books, displayBook);

                    if (book3 != null) {

                        System.out.println(
                                "\nContacts in "
                                        + book3.bookName);

                        book3.displayContacts();

                    } else {

                        System.out.println(
                                "Address Book Not Found");
                    }
                    break;

                case 6:

                    if (books.isEmpty()) {

                        System.out.println(
                                "No Address Books Available");

                    } else {

                        System.out.println(
                                "\nAvailable Address Books:");

                        for (AddressBook b : books) {

                            System.out.println(
                                    "- " + b.bookName);
                        }
                    }
                    break;

                case 7:

                    check = false;
                    System.out.println("Thank You");
                    break;

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }

        sc.close();
    }
}