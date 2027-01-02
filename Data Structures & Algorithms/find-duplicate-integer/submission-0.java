class Solution {
    public int findDuplicate(int[] nums) {
        HashSet<Integer> ls=new HashSet<>();
        for(int i:nums){
            if(ls.contains(i)) return i;
            ls.add(i);
        }
        return 0;
    }
}
