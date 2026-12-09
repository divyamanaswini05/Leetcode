class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        ArrayList<Integer> res1 = new ArrayList<>();
        for(int i=0;i<n-k;i++){
            res1.add(nums[i]);
        }
        ArrayList<Integer> res2  = new ArrayList<>();
        for(int i=n-k;i<n;i++){
            res2.add(nums[i]);
        }
        int index=0;
        for(int num:res2){
            nums[index]=num;
            index++;
        }
        for(int num:res1){
            nums[index]=num;
            index++;
        }
    }
}