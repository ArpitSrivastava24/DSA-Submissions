class KthLargest {
    int k;
    ArrayList<Integer> ls;

    public KthLargest(int k, int[] nums) {
        ls=new ArrayList<>();
        for(int i:nums){
            ls.add(i);
        }
        this.k=k;
    }
    
    public int add(int val) {
        ls.add(val);
        Collections.sort(ls);
        return ls.get(ls.size()-k);
    }
}
