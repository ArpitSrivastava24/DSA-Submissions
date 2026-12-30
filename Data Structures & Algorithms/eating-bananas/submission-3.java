class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 1;
        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        while (left < right) {
            int mid = left + (right - left) / 2;
            long count = 0; // Use long to prevent integer overflow

            for (int pile : piles) {
                // Cleaner ceiling division: (pile + mid - 1) / mid
                count += pile/ mid;
                if(pile%mid<mid && pile%mid!=0) count+=1;
            }
            if (count <= h) {
                right = mid; // Speed works, try slower
            } else {
                left = mid + 1; // Too slow, increase speed
            }
        }
        return left;
    }
}