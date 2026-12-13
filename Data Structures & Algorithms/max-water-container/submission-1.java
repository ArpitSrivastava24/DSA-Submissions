class Solution {
    public int maxArea(int[] heights) {
        int maxi=0;
        int i=0;
        int j=heights.length-1;
        while(i<j){
            int width=j-i;
            int min=Math.min(heights[i],heights[j]);
            maxi=Math.max(maxi,(min*width));
            if(heights[i]<=heights[j]){
                i++;
            }
            else if(heights[i]>heights[j]){
                j--;
            }
        }
        return maxi;
    }
}
