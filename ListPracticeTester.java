import java.util.ArrayList;

public class ListPracticeTester {

    public static void main(String[] args) {
        // Uncomment one block at a time as you finish each method.
        // Printing an ArrayList shows its values, unlike printing an array.
        ListPractice practice = new ListPractice();

        System.out.println("=== withoutTeens ===");
        ArrayList<Integer> ages = new ArrayList<Integer>();
        ages.add(12);
        ages.add(13);
        ages.add(19);
        ages.add(20);
        System.out.println(ages + " -> " + practice.withoutTeens(ages));

        // my test
        ages.add(5);
        ages.add(10);
        System.out.println("Expected [12, 20, 5, 10]" + practice.withoutTeens(ages));

        System.out.println();
        System.out.println("=== withY ===");
        ArrayList<String> words = new ArrayList<String>();
        words.add("hi");
        words.add("hey");
        words.add("");
        System.out.println(words + " -> " + practice.withY(words));

        // my test
        words.add("dog");
        words.add("happy");
        System.out.println("Expected [hiy, y, dogy]" + practice.withY(words));
    }
}