class Solution {
    public int lengthOfLongestSubstring(String s) {
        List<Character> ls=new ArrayList<>();
        int maxi=0;
        int count=0;
        for(char i:s.toCharArray()){
            if(ls.contains(i)){
                while(ls.contains(i)){
                    ls.remove(0);
                }
                count=ls.size();
                ls.add(i);
                count++;
            }
            else{
                ls.add(i);
                count++;
            }
            maxi=Math.max(count,maxi);
        }
        return maxi;
    }
}
