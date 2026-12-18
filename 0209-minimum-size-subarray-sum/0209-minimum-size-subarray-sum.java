class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int left=0;
        int sum=0;
        int count=Integer.MAX_VALUE;

        for(int right=0;right<nums.length;right++){
            
            sum=sum+nums[right];
            

            while(sum>=target){
                count=Math.min(count,right-left+1);
                sum=sum-nums[left];
                left=left+1;
            }
            
        }
        if(count==Integer.MAX_VALUE){
            return 0;
        }else{
            return count;
        }
        
    }
}