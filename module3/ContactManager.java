import java.util.*;

public class ContactManager {
    public static void main(String[] args) {
        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: Add at least five contacts
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Grace Hopper", new Contact("Grace Hopper", "+1 617 555 0142"));
        contacts.put("Alan Turing", new Contact("Alan Turing", "+1 617 555 0188"));
        contacts.put("Katherine Johnson", new Contact("Katherine Johnson", "+1 617 555 0193"));
        contacts.put("Linus Torvalds", new Contact("Linus Torvalds", "+1 617 555 0177"));

        // Step 5: Look up a contact by name (known + unknown)
        System.out.println("=== Contact Lookup ===");
        lookupContact(contacts, "Ada Lovelace");
        lookupContact(contacts, "Unknown Person");

        // Step 6: Print sorted list
        System.out.println("\n=== All Contacts ===");
        printSortedContacts(contacts);

        // Optional Next Step: Test removing a contact and printing again
        // removeContact(contacts, "Linus Torvalds");
        // System.out.println("\n=== After Removal ===");
        // printSortedContacts(contacts);
    }

    private static void lookupContact(HashMap<String, Contact> contacts, String name) {
        Contact found = contacts.get(name);
        if (found == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(found);
        }
    }

    private static void printSortedContacts(HashMap<String, Contact> contacts) {
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        for (Contact contact : sorted) {
            System.out.println(contact);
        }
    }

    // Optional Next Step: Removes a contact by name from the HashMap
    public static void removeContact(HashMap<String, Contact> contacts, String name) {
        contacts.remove(name);
    }
}