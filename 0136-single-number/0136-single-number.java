class Solution {
    public int singleNumber(int[] nums) {
        HashMap <Integer,Integer> d = new HashMap <>();

        for(int i=0;i<nums.length;i++){
            if(d.containsKey(nums[i])){
                d.put(nums[i],d.get(nums[i])+1);
            }else{
                d.put(nums[i],1);
            }
        }
        for(int k:d.keySet()){
            if(d.get(k)==1){
                return k;
            }
        }
        return 0;
    }
}