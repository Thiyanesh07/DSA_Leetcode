class Solution {
    public int maxScore(int[] card, int k) {
        int tot = 0;
        for (int i = 0; i < k; i++) tot += card[i];

        int best = tot;
        int r = card.length - 1;

        for (int i = k - 1; i >= 0; i--) {
            tot = tot - card[i] + card[r--];
            best = Math.max(best, tot);
        }
        return best;
    }
}