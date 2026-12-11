class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0)return 0;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int count=0;
        int x=0,longest=1;
        for(int num:set){
            if(!set.contains(num-1)){
                count=1;
                x=num;
                while(set.contains(x+1)){
                    count++;
                    x+=1;
                }
                longest=Math.max(longest,count);
            }

        }
        return longest;
    }
}