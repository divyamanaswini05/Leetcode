class Solution {
    public int maxProduct(int[] nums) {
        int prefixsum=1;
        int suffixsum=1;
        int ans =Integer.MIN_VALUE;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(prefixsum==0){
                prefixsum=1;
            }
            if(suffixsum==0){
                suffixsum=1;
            }
            prefixsum*=nums[i];
            suffixsum*=nums[n-i-1];
            ans=Math.max(ans,Math.max(prefixsum, suffixsum));
        }
        return ans;
    }
}