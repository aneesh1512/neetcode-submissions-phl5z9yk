class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int ans = 0;
        int[] leftmin = new int[n];
        leftmin[0] = height[0];
        for(int i = 1; i < n; i++){
            leftmin[i] = Math.max(leftmin[i-1], height[i]);
        }
        int[] rightmin = new int[n];
        rightmin[n-1] = height[n-1];
        for(int i = n-2; i >= 0; i--){
            rightmin[i] = Math.max(rightmin[i+1], height[i]);
        }

        for(int i = 0; i < n; i++){
            int leftmax = height[i];
            int rightmax =  height[i];


            ans += Math.min(rightmin[i], leftmin[i]) - height[i];

        }   
        return ans;
    }

}
