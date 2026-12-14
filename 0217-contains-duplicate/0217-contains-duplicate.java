class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n = nums.length;
        int a = 0;
        Set<Integer> hs = new HashSet<>();
        for(int i =0; i<n; i++){
            if(hs.contains(nums[i])){
                return true;
            }
            hs.add(nums[i]);
        }
        return false;
    }
}