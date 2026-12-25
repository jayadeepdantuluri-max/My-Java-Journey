class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        ArrayList <Integer> list = new ArrayList <>();
        int smallest=min(nums);
        int largest= max(nums);
        HashSet <Integer> d = new HashSet <>();
        for(int i=0;i<nums.length;i++){
            d.add(nums[i]);
        }
        for(int i=smallest;i<=largest;i++){
            if(!d.contains(i)){
                list.add(i);
            }
        }
        return list;
    }


    int max(int[] nums){
        int max=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }
        return max;
    }
    int min(int[] nums){
        int min=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]<min){
                min=nums[i];
            }
        }
        return min;
    }
}
