class Solution {
    public int findNumbers(int[] nums) {
        int n = 0;
        for(int i = 0 ; i < nums.length ; i++){
            int count = 0;
            int digit = nums[i];
            while(digit>0){
                count++;
                digit = digit/10;
            }
        
            if(count % 2 == 0){
                n++;
            }
        }
        return n;
    }
}