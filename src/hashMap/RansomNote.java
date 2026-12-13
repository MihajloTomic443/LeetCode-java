
package hashMap;

import java.util.HashMap;
import java.util.Map;

/*
 * LeetCode 383 - Ransom Note
 *
 * Difficulty: Easy
 * Topic: Hash Maps
 *
 * Time Complexity: O(n + m)
 *
 * Space Complexity: O(k)
 *
 * Idea:
 * Count the occurrences of each character in magazine using a HashMap.
 * Iterate through ransomNote and decrease the count of each required character.
 * If a character is not available, return false.
 * Remove characters from the map when their count reaches zero.
 *
 * Learned:
 * - Learned how to use HashMap to count character frequencies.
 * - Practiced using getOrDefault() to count occurrences.
 * - Learned how to decrease stored frequencies when characters are used.
 * - Practiced using containsKey() and remove() with HashMap.
 *
 * Solved: 2026-12-13
 */

public class RansomNote {

    public boolean canConstruct(String ransomNote, String magazine) {

        if (ransomNote.length() > magazine.length()) return false;

        Map<Character, Integer> map = new HashMap();

        for (int i = 0; i < magazine.length(); i++) {
            map.put(magazine.charAt(i), map.getOrDefault(magazine.charAt(i), 0) + 1);
        }

        for (int i = 0; i < ransomNote.length(); i++) {
            if (map.containsKey(ransomNote.charAt(i))) {
                map.put(ransomNote.charAt(i), map.get(ransomNote.charAt(i)) - 1);

                if (map.get(ransomNote.charAt(i)) == 0) {
                    map.remove(ransomNote.charAt(i));
                }

                continue;
            }

            return false;
        }

        return true;
    }
}
