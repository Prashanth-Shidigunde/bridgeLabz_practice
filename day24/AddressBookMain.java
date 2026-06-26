package day24;

import java.util.Scanner;

public class AddressBookMain {

    static Scanner sc = new Scanner(System.in);
    static AddressBookSystem system = new AddressBookSystem();

    public static void main(String[] args) {

        boolean check = true;

        while (check) {

            System.out.println("\n===== ADDRESS BOOK SYSTEM =====");
            System.out.println("1. Create Address Book");
            System.out.println("2. Select Address Book");
            System.out.println("3. Display Address Books");
            System.out.println("4. Search Person By City");
            System.out.println("5. View Persons By City");
            System.out.println("6. Count Contacts By City");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Address Book Name: ");
                    String bookName = sc.nextLine();
                    system.addAddressBook(bookName);
                    break;

                case 2:

                    System.out.print("Enter Address Book Name: ");
                    String name = sc.nextLine();

                    AddressBook book = system.getAddressBook(name);

                    if (book == null) {
                        System.out.println("Address Book Not Found!");
                        break;
                    }

                    boolean back = false;

                    while (!back) {

                        System.out.println("\n===== " + name.toUpperCase() + " =====");
                        System.out.println("1. Add Contact");
                        System.out.println("2. Edit Contact");
                        System.out.println("3. Delete Contact");
                        System.out.println("4. Display Contacts");
                        System.out.println("5. Sort By Name");
                        System.out.println("6. Sort By City");
                        System.out.println("7. Sort By State");
                        System.out.println("8. Back");

                        System.out.print("Enter Choice: ");

                        int choice1 = sc.nextInt();
                        sc.nextLine();

                        switch (choice1) {

                            case 1:
                                book.add();
                                break;

                            case 2:
                                System.out.print("Enter First Name: ");
                                book.editContact(sc.nextLine());
                                break;

                            case 3:
                                System.out.print("Enter First Name: ");
                                book.deleteContact(sc.nextLine());
                                break;

                            case 4:
                                book.displayContacts();
                                break;

                            case 5:
                                book.sortByName();
                                break;

                            case 6:
                                book.sortByCity();
                                break;

                            case 7:
                                book.sortByState();
                                break;

                            case 8:
                                back = true;
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }
                    }
                    break;

                case 3:
                    system.displayAddressBooks();
                    break;

                case 4:
                    System.out.print("Enter City: ");
                    system.searchByCity(sc.nextLine());
                    break;

                case 5:
                    system.viewPersonsByCity();
                    break;

                case 6:
                    System.out.print("Enter City: ");
                    system.countContactsInCity(sc.nextLine());
                    break;

                case 7:
                    check = false;
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}