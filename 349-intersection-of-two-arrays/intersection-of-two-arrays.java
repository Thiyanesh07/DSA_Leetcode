class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> s = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();
        
    
        for (int num : nums1) {
            s.add(num);
        }
        for (int num : nums2) {
            s2.add(num);
        }

        
        List<Integer> list = new ArrayList<>();
        for (int x : s) {
            if (s2.contains(x)) {
                list.add(x);
            }
        }

        int[] array = list.stream()
                          .mapToInt(Integer::intValue)
                          .toArray();
                
        return array;
    }
}
