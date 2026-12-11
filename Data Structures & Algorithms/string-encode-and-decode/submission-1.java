class Solution {

    public String encode(List<String> strs) {
       StringBuilder sb=new StringBuilder();
       for(String i:strs){
            sb.append(i.length()+"#"+i);
       }
       return sb.toString();
    }

    public List<String> decode(String str) {
        // 2#we3#say1#:3#yes10#!@#$%^&*()
        List<String> ans=new ArrayList<>();
        int i=0;
        while(i<str.length()){
            int j=i;
            while(str.charAt(j)!='#'){
                j++;
            }

            int size=Integer.parseInt(str.substring(i,j));
            System.out.println(size);
            ans.add(str.substring((j+1),(j+1+size)));
            i=j+1+size;
        }
        return ans;
    }
}
