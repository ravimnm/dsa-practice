class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] memo=new int[nums.length][nums.length];
        return solve(nums,memo,0,-1);
    }
    int solve(int[] nums, int[][] memo, int i, int prevIdx){
        if(nums.length==i) return 0;
        if(memo[i][prevIdx+1]!=0) return memo[i][prevIdx+1];
        int skip=solve(nums,memo,i+1,prevIdx);
        int take=0;
        if(prevIdx==-1 || nums[i]>nums[prevIdx]){
            take=1+solve(nums,memo,i+1,i);
        }
        memo[i][prevIdx+1]=Math.max(take,skip);
        return memo[i][prevIdx+1];
    }
}