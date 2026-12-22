
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Step 1: Calculate character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Step 2: Sort frequencies
        Arrays.sort(freq);

        // Step 3: Count distinct characters
        int distinct = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        
        int remove = distinct - k;

        if (remove <= 0) {
            return 0;
        }

        int deletions = 0;

        for (int i = 0; i < remove; i++) {
            deletions += freq[i + (26 - distinct)];
        }

        return deletions;
    }
}
