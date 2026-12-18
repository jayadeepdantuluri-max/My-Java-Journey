class Solution {
    public int minOperations(int[] nums) {
        HashMap <Integer,Integer> d=new HashMap <>();
        for(int i=0;i<nums.length;i++){
            if(d.containsKey(nums[i])){
                d.put(nums[i],d.get(nums[i])+1);
            }else{
                d.put(nums[i],1);
            }
        }
        
        int count=0;
        for(Integer k : d.keySet()){
            if(d.get(k)>1){
                count+=(d.get(k)+2)/3;
            }else{
                return -1;
            }
        }
        return count;
    }
}
