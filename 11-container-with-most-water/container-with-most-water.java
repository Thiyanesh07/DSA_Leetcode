class Solution {
    public int maxArea(int[] height) {

        int best = 0;
        int left = 0, right = height.length - 1;

        while(left < right){
            int l = right - left;
            int h = Math.min(height[left], height[right]);

            int area = l * h;

            best = Math.max(best, area);

            if(height[left] < height[right]) left++;

            else right--;

        }

        return best;
        
    }
}