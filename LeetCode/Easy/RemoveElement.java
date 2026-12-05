class Solution {
    public int removeElement(int[] nums, int val) {
        int index=0;
        int k=0;
        for(int i=0;i<nums.length;i++){
            
            if(nums[i]!=val){
                k++;
                nums[index]=nums[i];
                index++;
            }
        }
        return k;
    }
}