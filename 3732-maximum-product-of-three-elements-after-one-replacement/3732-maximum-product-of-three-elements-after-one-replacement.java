class Solution {
    public long maxProduct(int[] nums) {
        long a=0,b=0;
        for(int num : nums){
            num=Math.abs(num);
            if(num>a){
                b=a;
                a=num;
            }
            else if(num>b){
                b=num;
            }
        }
        return a*b*100000;
    }
}