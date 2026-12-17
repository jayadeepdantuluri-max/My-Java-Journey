class Solution {
    public int majorityElement(int[] nums) {
        LinkedHashMap <Integer,Integer> d = new LinkedHashMap <>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(d.containsKey(nums[i])){
                d.put(nums[i],d.get(nums[i])+1);
            }else{
                d.put(nums[i],1);
            }
        }
        for(Integer k : d.keySet()){
            if(d.get(k)>n/2){
                return k;
            }
        }
        return -1;
    }
}