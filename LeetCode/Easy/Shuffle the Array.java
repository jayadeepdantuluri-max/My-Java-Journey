class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr = new int[2*n];
        int index=0;
        for(int i=0;i<arr.length;i+=2){
            arr[i]=nums[index];
            index++;
        }
        for(int i=1;i<arr.length;i+=2){
            arr[i]=nums[index];
            index++;
        }
        return arr;
    }
}