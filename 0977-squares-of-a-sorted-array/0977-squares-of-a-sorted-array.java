class Solution {
    public int[] sortedSquares(int[] nums) {

        for(int i =0; i <= nums.length-1;i++){
            int a= (int) Math.pow(nums[i],2);
            nums[i] = a;
        }
        Arrays.sort(nums);
        return nums;
    }
}