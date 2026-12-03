class Solution {
    public int minStartValue(int[] nums) {
        int minsum = 0;
        int sum = 0;
        for(int num : nums){
            sum += num;
            minsum = Math.min(sum,minsum);
        }

        return 1-minsum;
    }
}