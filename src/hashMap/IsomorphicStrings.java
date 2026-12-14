
package hashMap;

import java.util.HashMap;
import java.util.Map;

/*
 * LeetCode 205 - Isomorphic Strings
 *
 * Difficulty: Easy
 * Topic: Hash Maps
 *
 * Time Complexity: O(n)
 *
 * Space Complexity: O(n)
 *
 * Idea:
 * Use two HashMaps to store character mappings in both directions.
 * The first map stores mappings from s to t.
 * The second map stores mappings from t to s.
 * Check existing mappings before adding new ones.
 * Return false if any mapping is inconsistent.
 *
 * Learned:
 * - Learned how to use two HashMaps for bidirectional mapping.
 * - Practiced checking existing character mappings.
 * - Learned how to prevent multiple characters from mapping to the same character.
 * - Practiced maintaining one-to-one character relationships.
 *
 * Solved: 2026-12-14
 */

public class IsomorphicStrings {

    public boolean isIsomorphic(String s, String t) {
        Map<Character, Character> map1 = new HashMap<>();
        Map<Character, Character> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);

            if (map1.containsKey(a)) {
                if (map1.get(a) != b) return false;
            } else {
                map1.put(a, b);
            }

            if (map2.containsKey(b)) {
                if (map2.get(b) != a) return false;
            } else {
                map2.put(b, a);
            }
        }

        return true;
    }
}
