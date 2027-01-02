class Solution {
    public int findDuplicate(int[] nums) {
        ArrayList<Integer> ls=new ArrayList<>();
        for(int i:nums){
            if(ls.contains(i)) return i;
            ls.add(i);
        }
        return 0;
    }
}
