class Solution {
    public int longestOnes(int[] nums, int k) {
        int best = 0;
        int l = 0;
        int z = 0;
        for(int r = 0; r < nums.length; r++){
            if(nums[r] == 0) z++;
            
            while(z > k){
                if(nums[l] == 0) z--;
                l++;
            }

            int len = r - l + 1;
            best = Math.max(best, len);
        }
        
        return best;
    }
}