class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int s=s1.length();
        char[] s1s = s1.toCharArray();
            Arrays.sort(s1s);
            String s1sorted = new String(s1s);
        for(int i=0;i<=s2.length()-s;i++){
            int j=i+s;
            String temp=s2.substring(i,j);
            char[] chars = temp.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            if(s1sorted.equals(sorted)) return true;
        }
        return false;
    }
}
