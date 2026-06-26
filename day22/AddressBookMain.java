package day22;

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
            System.out.println("5. Search Person By State");
            System.out.println("6. Exit");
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
                        System.out.println("5. Back");

                        int choice1 = sc.nextInt();
                        sc.nextLine();

                        switch (choice1) {

                            case 1:
                                book.add();
                                break;

                            case 2:
                                System.out.print("Enter Name: ");
                                book.editContact(sc.nextLine());
                                break;

                            case 3:
                                System.out.print("Enter Name: ");
                                book.deleteContact(sc.nextLine());
                                break;

                            case 4:
                                book.displayContacts();
                                break;

                            case 5:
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
                    System.out.print("Enter State: ");
                    system.searchByState(sc.nextLine());
                    break;

                case 6:
                    check = false;
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}