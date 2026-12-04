class Solution {
    public int mySqrt(int x) {
        int low = 0;
        int high = x;

        while(high >= low){
            int mid = low + (high - low) / 2;
            if(mid == 0 || mid <= x / mid){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }

        return high;
    }
}