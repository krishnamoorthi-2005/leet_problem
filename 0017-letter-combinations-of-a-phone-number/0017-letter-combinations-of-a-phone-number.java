import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Solution {
    public List<String> letterCombinations(String digits) {
        // 1. Guard clause: Handle the empty input edge case immediately
        if (digits == null || digits.length() == 0) {
            return new ArrayList<>();
        }

        // 2. Set up the keypad mapping
        HashMap<String, String> mob = new HashMap<>();
        mob.put("2", "abc");
        mob.put("3", "def");
        mob.put("4", "ghi");
        mob.put("5", "jkl");
        mob.put("6", "mno");
        mob.put("7", "pqrs");
        mob.put("8", "tuv");
        mob.put("9", "wxyz");

        // 3. Create the results list and seed it with an empty string to kickstart combinations
        List<String> result = new ArrayList<>();
        result.add(""); 

        // 4. Loop through every digit in the input string
        for (int i = 0; i < digits.length(); i++) {
            char digit = digits.charAt(i);
            String letters = mob.get(String.valueOf(digit)); 
            
            List<String> temp = new ArrayList<>();
            
            // 5. Combine everything currently in 'result' with the letters of the current digit
            for (String savedString : result) {
                for (int j = 0; j < letters.length(); j++) {
                    // Combine the existing string with the new character and save to temp
                    temp.add(savedString + letters.charAt(j));
                }
            }
            
            // 6. Update result to be the freshly built temporary list
            result = temp;
        }

        return result;
    }
}