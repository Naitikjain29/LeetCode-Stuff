
import java.util.*;

class Solution {

    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        // Store character positions in t
        HashMap<Character, ArrayList<Integer>> map = new HashMap<>();

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);

            map.putIfAbsent(ch, new ArrayList<>());
            map.get(ch).add(i);
        }

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        // Prefix matching
        left[0] = -1;

        for (int i = 0; i < n; i++) {

            ArrayList<Integer> list = map.get(s.charAt(i));

            if (list == null) {
                left[i + 1] = -2;
                continue;
            }

            int pos = Collections.binarySearch(list, left[i] + 1);

            if (pos < 0) pos = -pos - 1;

            if (pos == list.size() || left[i] == -2) {
                left[i + 1] = -2;
            } else {
                left[i + 1] = list.get(pos);
            }
        }

        // Suffix matching
        right[n] = m;

        for (int i = n - 1; i >= 0; i--) {

            ArrayList<Integer> list = map.get(s.charAt(i));

            if (list == null) {
                right[i] = -1;
                continue;
            }

            int pos = Collections.binarySearch(list, right[i + 1] - 1);

            if (pos < 0) pos = -pos - 2;

            if (pos < 0 || right[i + 1] == -1) {
                right[i] = -1;
            } else {
                right[i] = list.get(pos);
            }
        }

        // Try replacing one character
        for (int i = 0; i < n; i++) {

            if (left[i] != -2 &&
                right[i + 1] != -1 &&
                left[i] + 1 < right[i + 1]) {

                return true;
            }
        }

        return false;
    }
}
