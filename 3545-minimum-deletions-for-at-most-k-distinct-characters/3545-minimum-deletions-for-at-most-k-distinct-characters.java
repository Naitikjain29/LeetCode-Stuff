
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequency
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store non-zero frequencies
        ArrayList<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // Sort frequencies
        Collections.sort(list);

        int deletions = 0;
        int distinct = list.size();

        // Remove smallest frequencies
        while (distinct > k) {
            deletions += list.get(0);
            list.remove(0);
            distinct--;
        }

        return deletions;
    }
}
