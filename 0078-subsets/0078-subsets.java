class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        return bt(curr,ans,nums,0);
    }
    public List<List<Integer>> bt(List<Integer> curr, List<List<Integer>> ans, int[] nums, int start){
        ans.add(new ArrayList<>(curr));
        for(int i=start;i<nums.length;i++){
            curr.add(nums[i]);
            bt(curr,ans,nums,i+1);
            curr.remove(curr.size()-1);
        }
        return ans;
    }
}