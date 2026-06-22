package day24;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AddressBookSystem {

    private Map<String, AddressBook> addressBooks = new HashMap<>();
    private Map<String, List<Contact>> cityDictionary = new HashMap<>();

    public void addAddressBook(String name) {

        if (addressBooks.containsKey(name)) {
            System.out.println("Address Book already exists!");
            return;
        }

        addressBooks.put(name, new AddressBook());

        System.out.println("Address Book Created Successfully!");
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

        addressBooks.keySet()
                .forEach(System.out::println);
    }

    public void searchByCity(String city) {

        List<Contact> result =
                addressBooks.values()
                        .stream()
                        .flatMap(book -> book.getContacts().stream())
                        .filter(contact ->
                                contact.getCity().equalsIgnoreCase(city))
                        .toList();

        if (result.isEmpty()) {
            System.out.println("No Person Found in City : " + city);
            return;
        }

        result.forEach(System.out::println);
    }

    public void searchByState(String state) {

        List<Contact> result =
                addressBooks.values()
                        .stream()
                        .flatMap(book -> book.getContacts().stream())
                        .filter(contact ->
                                contact.getState().equalsIgnoreCase(state))
                        .toList();

        if (result.isEmpty()) {
            System.out.println("No Person Found in State : " + state);
            return;
        }

        result.forEach(System.out::println);
    }

    public void viewPersonsByCity() {

        cityDictionary = addressBooks.values()
                .stream()
                .flatMap(book -> book.getContacts().stream())
                .collect(Collectors.groupingBy(Contact::getCity));

        cityDictionary.forEach((city, persons) -> {

            System.out.println("\nCity : " + city);

            persons.forEach(System.out::println);
        });
    }

    public void countByCity() {

        Map<String, Long> cityCount =
                addressBooks.values()
                        .stream()
                        .flatMap(book -> book.getContacts().stream())
                        .collect(Collectors.groupingBy(
                                Contact::getCity,
                                Collectors.counting()));

        cityCount.forEach((city, count) ->
                System.out.println(city + " : " + count));
    }

    public void countContactsInCity(String city) {

        long count =
                addressBooks.values()
                        .stream()
                        .flatMap(book -> book.getContacts().stream())
                        .filter(contact ->
                                contact.getCity().equalsIgnoreCase(city))
                        .count();

        System.out.println("Contacts in " + city + " : " + count);
    }
}