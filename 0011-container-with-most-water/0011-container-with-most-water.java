class Solution {
       public int maxArea(int[] height) {
        int area=0;
        int left=0;
        int right=height.length-1;
        area=(right-left)*Math.min(height[left],height[right]);
        while(left<right){
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
            area=Math.max(area,(right-left)*Math.min(height[left],height[right]));

        }
        return area;



        
    }
}