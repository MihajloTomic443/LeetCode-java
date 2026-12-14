
package hashMap;

import java.util.HashMap;
import java.util.Map;

/*
 * LeetCode #290 - Word Pattern
 * Difficulty: Easy
 * Topic: Hash Maps
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * Idea:
 * Use two HashMaps to establish a one-to-one mapping
 * between pattern characters and words.
 *
 * Learned:
 * Bidirectional mapping, String split(), and String equals().
 *
 * Solved: 2026-12-14
 */

public class WordPattern {

    public boolean wordPattern(String pattern, String s) {
        Map<Character, String> map1 = new HashMap<>();
        Map<String, Character> map2 = new HashMap<>();
        String[] words = s.split(" ");

        if(pattern.length() != words.length) return false;

        for(int i = 0; i < pattern.length(); i++){

            if(map1.containsKey(pattern.charAt(i))){
                if(!(map1.get(pattern.charAt(i)).equals(words[i]))){
                    return false;
                }
            } else{
                map1.put(pattern.charAt(i), words[i]);
            }

            if(map2.containsKey(words[i])){
                if(!(map2.get(words[i]) == pattern.charAt(i))){
                    return false;
                }
            } else {
                map2.put(words[i], pattern.charAt(i));
            }
        }
        return true;
    }
}
