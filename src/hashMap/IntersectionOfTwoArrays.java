
package hashMap;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/*
 * LeetCode #349 - Intersection of Two Arrays
 * Difficulty: Easy
 * Topic: Hash Maps / HashSet
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(n)
 *
 * Idea:
 * Store elements from nums1 in a HashSet.
 * Check nums2 for common elements and remove found elements
 * to avoid duplicates.
 *
 * Learned:
 * HashSet contains(), add(), remove(), and Arrays.copyOf().
 *
 * Solved: 2026-12-14
 */

public class IntersectionOfTwoArrays {

    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        int[] sol = new int[nums2.length];
        int cnt = 0;
        for (int i : nums1) {
            set.add(i);
        }
        for (int i : nums2) {
            if (set.contains(i)) {
                sol[cnt] = i;
                cnt++;
                set.remove(i);
            }
        }
        return Arrays.copyOf(sol,cnt);
    }
}
