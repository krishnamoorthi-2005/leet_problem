class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int i = nums.length-1;
        int j = nums.length-2;
        int a =(nums[i]-1)*(nums[j]-1);
        return a;
    }
    
}