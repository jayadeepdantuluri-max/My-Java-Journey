class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap <Integer,Integer> d = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(d.containsKey(arr[i])){
                d.put(arr[i],d.get(arr[i])+1);
            }else{
                d.put(arr[i],1);
            }
        }
        ArrayList <Integer> list=new ArrayList<>();
        for(int k:d.keySet()){
            list.add(d.get(k));
        }
        int[] nums=new int[list.size()];
        for(int i=0;i<nums.length;i++){
            nums[i]=list.get(i);
        }
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]) return false;
        }
        return true;
    }
}