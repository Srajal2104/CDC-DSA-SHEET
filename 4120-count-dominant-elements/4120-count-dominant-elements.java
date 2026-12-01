class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;
        int ans=0;
        for(int i=0;i<n;i++){
            if(nums[i]*2>=nums[Math.max(0,i-1)] + nums[Math.min(n-1,i+1)]){
                ans++;
            }
        }
        return ans;
    }
}