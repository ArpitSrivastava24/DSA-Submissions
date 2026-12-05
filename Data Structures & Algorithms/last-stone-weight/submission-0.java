class Solution {
    public int lastStoneWeight(int[] stones) {
        Queue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:stones){
            pq.offer(i);
        }
        while(pq.size()>1){
        int x=pq.poll();
        int y=pq.poll();
        if(x<y || x>y ){
            pq.offer(Math.abs(x-y));
        }
        }
        if(pq.isEmpty()) return 0;
        else return pq.peek();
    }
}
