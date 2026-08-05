class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
      Set <Integer> myset =new HashSet<>();
      for(int i=0;i < nums.length;i++){
            if(myset.contains(nums[i])){
                return true;
            }
            myset.add(nums[i]);
            if( myset.size() > k){
                myset.remove(nums[i-k]);
            }

        }
        return false;  
    }
}