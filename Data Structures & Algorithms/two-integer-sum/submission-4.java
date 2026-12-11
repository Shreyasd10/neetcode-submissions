class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> sum = new HashMap<>();
        int[] res = new int[2];
        for(int i = 0; i <nums.length; i++ ){
            int diff = target - nums[i];
            if(!sum.containsKey(diff)){
                sum.put(nums[i],i );
            }else{
                res[0] = sum.get(diff);
                res[1] = i;
            }
        }
    return res;
    }
}
