class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int op=operations.length;
        int n=nums.length;
        Map<Integer,Integer> hm=new HashMap<>();
        for(int i=op-1;i>=0;i--){
            hm.put(operations[i][0],hm.getOrDefault(operations[i][1],operations[i][1]));
        }
        for(int i=0;i<n;i++){
            nums[i]=hm.getOrDefault(nums[i],nums[i]);
        }
        return nums;
    }
}