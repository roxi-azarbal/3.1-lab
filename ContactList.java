import java.util.ArrayList;

public class ContactList {

    // instance variable
    private ArrayList<String> contactList;

    // Read REQ 04
    public ContactList() {
        contactList = new ArrayList<>();
    }

    // Read REQ 05
    private int findInsertLocation(String name) { // FIX
        for (int i = 0; i < contactList.size(); i++) {
            if (name.compareTo(contactList.get(i)) < 0) {
                return i;
            }
        }
        return contactList.size();
    }

    // Read REQ 06
    public boolean add(String name) { // FIX
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("name must not be null or empty");
        }

        for (int i = 0; i < contactList.size(); i++) {
            if (name.equals(contactList.get(i))) {
                return false;
            }
        }

        int index = findInsertLocation(name);
        contactList.add(index, name);
        return true;

    }

    // Read REQ 07
    public void add(ArrayList<String> names) {
        if (names == null) {
            throw new IllegalArgumentException("names must not be null");
        }

        for (int i = 0; i < names.size(); i++) {
            add(names.get(i)); // FIX/understand
        }

    }

    // Read REQ 08
    public boolean remove(String name) {
        for (int i = 0; i < contactList.size(); i++) {
            if (contactList.get(i).equals(name)) {
                contactList.remove(i);// us
                return true;
            }
        }
        return false;
    }

    // Read REQ 09
    public void remove(ArrayList<String> names) {
        for (int i = 0; i < names.size(); i++) {
            remove(names.get(i));
        }
    }

    // Given
    public String toString() {
        return "Contact List: " + contactList.toString();
    }

    // Read REQ 10
    public String get(int index) {
        return contactList.get(index);
    }

    // Read REQ 10
    public int size() {
        return contactList.size();
    }

    // Read REQ 11
    public void clear() {
        contactList.clear();
    }

    public boolean containsIgnoreCase(String name) {
        for (int i = 0; i < contactList.size(); i++) {
            if (name.equalsIgnoreCase(contactList.get(i))) {
                return true;
            }
        }

        return false;
    }

    public ArrayList<String> findByPrefix(String prefix) {
        ArrayList<String> result = new ArrayList<>();

        for (int i = 0; i < contactList.size(); i++) {
            if (contactList.get(i).startsWith(prefix)) {
                result.add(contactList.get(i));
            }
        }

        return result;
    }
}