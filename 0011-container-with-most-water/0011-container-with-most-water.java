class Solution {
    public int maxArea(int[] height) {
        if(height.length==0 || height.length==1) return 0;
        int maxArea=0;
        int left=0,right=height.length-1;
        int currHeight=0;
        while(left<right){
            currHeight=Math.min(height[left],height[right]);
            maxArea=Math.max(maxArea,currHeight*(right-left));
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }
}