class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> set  = new HashSet<>();
        List<Integer> res = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int num:nums){
            set.add(num);
        }
        for(int i =0;i<n;i++){
            if(!set.contains(i+1)){
                res.add(i+1);
            }
        }
          
        return res;
    }
}