import java.util.ArrayList;

public class ContactListTester {

    public static void main(String[] args) {
        // Uncomment one block at a time as you finish each method.
        // Each block starts a new ContactList, so it does not depend on the block
        // before it.

        // TEST 04
        System.out.println("=== ContactList() ===");
        ContactList empty = new ContactList();
        System.out.println("new list -> " + empty);
        // my test
        ContactList newList = new ContactList();
        System.out.println("Expected Contact List: [] -> " + newList);

        // TEST 05
        System.out.println();
        System.out.println("=== findInsertLocation() ===");
        ContactList sorted = new ContactList();
        sorted.add("Aaron");
        sorted.add("Bob");
        sorted.add("Dave");
        System.out.println("Expected Dave at index 2" + sorted.get(2));

        // TEST 06
        System.out.println();
        System.out.println("=== add(String name) ===");
        ContactList one = new ContactList();
        System.out.println("add(\"Bob\") -> " + one.add("Bob") + ", " + one);
        System.out.println("add(\"Alice\") -> " + one.add("Alice") + ", " + one);
        System.out.println("add(\"Charlie\") -> " + one.add("Charlie") + ", " + one);
        System.out.println("add(\"Alice\") -> " + one.add("Alice") + ", " + one);
        System.out.println("add(\"alice\") -> " + one.add("alice") + ", " + one);
        // my test
        System.out.println("add Roxi (expected true): " + one.add("Roxi"));
        System.out.println("Expected [Alice, Bob, Charlie, Roxi, alice]: " + one);

        // TEST 07
        System.out.println();
        System.out.println("=== add(ArrayList<String> names) ===");
        ContactList many = new ContactList();
        ArrayList<String> names = new ArrayList<String>();
        names.add("Charlie");
        names.add("Alice");
        names.add("Bob");
        names.add("Alice");
        many.add(names);
        System.out.println(names + " -> " + many);
        // my test
        names.add("Jack");
        many.add(names);
        System.out.println("Expected [Alice, Bob, Charlie, Jack] " + many);

        // TEST 08
        System.out.println();
        System.out.println("=== remove(String name) ===");
        ContactList two = new ContactList();
        two.add("Alice");
        two.add("Bob");
        System.out.println("remove(\"Alice\") -> " + two.remove("Alice") + ", " +
                two);
        System.out.println("remove(\"Zed\") -> " + two.remove("Zed") + ", " + two);
        System.out.println("remove(\"Bob\") -> " + two.remove("Bob") + ", " + two);
        System.out.println("remove(\"Bob\") -> " + two.remove("Bob") + ", " + two);
        // my test
        two.add("Ayla");
        System.out.println("Remove Ayla (expected true): " + two.remove("Ayla"));
        System.out.println("Expected []: " + two);

        // System.out.println();
        // System.out.println("=== remove(ArrayList<String> names) ===");
        // ContactList three = new ContactList();
        // three.add("Alice");
        // three.add("Bob");
        // three.add("Charlie");
        // ArrayList<String> gone = new ArrayList<String>();
        // gone.add("Bob");
        // gone.add("Fred");
        // three.remove(gone);
        // System.out.println(gone + " -> " + three);

        // System.out.println();
        // System.out.println("=== get(int index) and size() ===");
        // ContactList four = new ContactList();
        // four.add("Alice");
        // four.add("Bob");
        // four.add("Charlie");
        // System.out.println("get(0) -> " + four.get(0));
        // System.out.println("get(2) -> " + four.get(2));
        // System.out.println("size() -> " + four.size());

        // System.out.println();
        // System.out.println("=== clear() ===");
        // ContactList five = new ContactList();
        // five.add("Alice");
        // five.add("Bob");
        // five.clear();
        // System.out.println("after clear -> " + five + ", size() -> " + five.size());
    }
}