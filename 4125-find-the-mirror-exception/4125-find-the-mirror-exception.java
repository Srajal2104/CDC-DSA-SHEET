class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        for(int num : nums){
            hs.add(num);
        }
        for(int num : nums){
            int temp=num;
            int rev=0;
            while(temp!=0){
                int d=temp%10;
                rev=rev*10+d;
                temp/=10;
            }
            if(!hs.contains(rev)){
                return num;
            }
        }
        return -1;
    }
}