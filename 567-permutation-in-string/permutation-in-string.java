class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        char[] arr = s1.toCharArray();
        Arrays.sort(arr);
        String sortedS1 = new String(arr);

        for (int i = 0; i <= s2.length() - s1.length(); i++) {

            String sub = s2.substring(i, i + s1.length());

            char[] subArr = sub.toCharArray();
            Arrays.sort(subArr);

            String sortedSub = new String(subArr);

            if (sortedS1.equals(sortedSub)) {
                return true;
            }
        }

        return false;
    }
}
