import java.util.ArrayList;

public class ListPractice {

    // Read REQ 02
    public ArrayList<Integer> withoutTeens(ArrayList<Integer> nums) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) < 13 || nums.get(i) > 19) {
                result.add(nums.get(i));
            }
        }

        return result;
    }

    // Read REQ 03
    public ArrayList<String> withY(ArrayList<String> strs) {
        ArrayList<String> result = new ArrayList<>();

        for (int i = 0; i < strs.size(); i++) {
            String word = strs.get(i);
            if (word.length() == 0 || word.charAt(word.length() - 1) != 'y') {
                result.add(word + "y");
            }
        }

        return result;
    }
}