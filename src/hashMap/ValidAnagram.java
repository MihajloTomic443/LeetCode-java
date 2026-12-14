package hashMap;

import java.util.HashMap;
import java.util.Map;

/*
 * LeetCode 242 - Valid Anagram
 *
 * Difficulty: Easy
 * Topic: Hash Maps
 *
 * Time Complexity: O(n)
 *
 * Space Complexity: O(n)
 *
 * Idea:
 * Count the occurrences of each character in the first string using a HashMap.
 * Iterate through the second string and decrease the count of each character.
 * Return false if a character is not available.
 * Remove characters when their count reaches zero.
 * If all characters are matched, return true.
 *
 * Learned:
 * - Practiced counting character frequencies using HashMap.
 * - Learned how to update existing values in a HashMap.
 * - Practiced comparing two strings regardless of character order.
 * - Reinforced the frequency counting pattern.
 *
 * Solved: 2026-12-14
 */

public class ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        Map<Character, Integer> map = new HashMap();

        for (int i = 0; i < s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        for(int i = 0; i < s.length(); i++){
            if(map.containsKey(t.charAt(i))){
                map.put(t.charAt(i), map.get(t.charAt(i)) - 1);

                if(map.get(t.charAt(i)) == 0){
                    map.remove(t.charAt(i));
                }
                continue;
            }
            return false;
        }
        return true;
    }
}
