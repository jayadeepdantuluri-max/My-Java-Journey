class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalsum = 0;
        for(int i=0;i<n;i++){
            totalsum+=nums[i];
        }

        long leftsum = 0;
        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;

        for(int i=0;i<nums.length;i++){
            leftsum+=nums[i];

            long leftAvg = leftsum/(i+1);

            long rightAvg = 0;

            if(i != n-1){
                long rightsum = totalsum - leftsum;
                rightAvg = rightsum/(n-i-1);
            }

            long ans = Math.abs(leftAvg - rightAvg);

            if(ans<minDiff){
                minDiff = ans;
                minIndex = i;
            }

        }
        return minIndex;
    }
}