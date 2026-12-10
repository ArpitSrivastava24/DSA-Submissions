public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for(int i:nums){
            count.put(i, count.getOrDefault(i,0)+1);
        }

        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);

        for(Map.Entry<Integer,Integer> entry:count.entrySet()){
            pq.offer(new int[]{entry.getValue(),entry.getKey()});
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[] ans=new int[k];
        for(int i=0;i<k;i++){
            int []curr=pq.poll();
            ans[i]=curr[1];
        }

        return ans;



    }
}