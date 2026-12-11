class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m=s.length();
        int n=t.length();
        int i=0,j=0,k=0;
        while(j<m && k<n){
            char ch=t.charAt(k);
            if(s.charAt(j)==ch){
                j++;
            }
            j=Math.max(j,i+1);
            if(s.charAt(i)==ch){
                i++;
            }
            k++;
        }
        return j==m;
    }
}