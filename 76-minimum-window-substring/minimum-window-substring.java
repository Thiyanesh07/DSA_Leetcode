class Solution {

    public boolean isValid(Map<Character, Integer> windowMap,
            Map<Character, Integer> targetMap) {

        for (char ch : targetMap.keySet()) {
            if (windowMap.getOrDefault(ch, 0) < targetMap.get(ch)) {
                return false;
            }
        }

        return true;
    }

    public String minWindow(String s, String t) {

        if (t.length() > s.length())
            return "";

        int left = 0;
        int best = Integer.MAX_VALUE;
        int start = 0;

        Map<Character, Integer> t_map = new HashMap<>();
        Map<Character, Integer> sub_map = new HashMap<>();

        for (char ch : t.toCharArray()) {
            t_map.put(ch, t_map.getOrDefault(ch, 0) + 1);
        }

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            sub_map.put(ch, sub_map.getOrDefault(ch, 0) + 1);

            while (isValid(sub_map, t_map)) {

                int len = right - left + 1;

                if (len < best) {
                    best = len;
                    start = left;
                }

                char outgoing = s.charAt(left);

                sub_map.put(outgoing, sub_map.get(outgoing) - 1);

                if (sub_map.get(outgoing) == 0) {
                    sub_map.remove(outgoing);
                }

                left++;
            }
        }

        return best == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + best);
    }
}
