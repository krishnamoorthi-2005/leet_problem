class Solution {
    public int maxArea(int[] height) {
       int maxarea =0;
       int left =0;
       int right = height.length-1;

       while(right > left){
        //area = width*height
        int h = Math.min(height[left],height[right]);
        int wid = right-left;
        int curarea = h * wid; 
        maxarea = Math.max(maxarea,curarea);

        if(height[right] > height[left]){
            left++;
        }
        else{
            right--;
        }
        }
        return maxarea;
    } 
       
}