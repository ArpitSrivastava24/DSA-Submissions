class Solution {
    public int longestConsecutive(int[] nums) {
       if(nums.length==0) return 0;
        HashSet<Integer> set=new HashSet<>();
        int maxCount=0;
        for(int i:nums){
            set.add(i);
        }
        for(int i:nums){
            if(!set.contains(i-1)){
            int count=0;
            int find=i;
            while(set.contains(find)){
                count++;
                find++;
            }
            maxCount=Math.max(maxCount,count);
            }

        }
        return maxCount;
    }
}
