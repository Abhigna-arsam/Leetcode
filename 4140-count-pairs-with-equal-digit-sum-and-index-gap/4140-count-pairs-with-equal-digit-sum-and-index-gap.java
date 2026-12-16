class Solution {
    public long countPairs(int[] nums, int d) {
        
            sumD(nums);
        
        HashMap<Integer, Integer> map = new HashMap<>();
        long cnt = 0;

        for (int j = d; j < nums.length; j++) {
            int val = nums[j - d];
            map.put(val, map.getOrDefault(val, 0) + 1);
            cnt += map.getOrDefault(nums[j], 0);
        }

        return cnt;
    }
    public static void sumD(int nums[]){
        
        for(int i =0; i<nums.length; i++){
            int sum =0, div=0,temp =nums[i];
            while(temp != 0){
              div = temp%10;
              sum+=div;
              temp/=10;
            }
            nums[i]=sum;
        }
    }
}