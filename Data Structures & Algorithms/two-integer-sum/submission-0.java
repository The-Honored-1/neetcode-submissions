class Solution {
    public int[] twoSum(int[] nums, int tar) {
      Map <Integer,Integer> a=new HashMap<>();
      for (int i=0;i<nums.length;i++){
        int cur=tar-nums[i];
        if(a.containsKey(cur)){
            return new int [] {a.get(cur),i};
        }else a.put(nums[i],i);
      }
      return new int[] {-1,-1};
    }
}
