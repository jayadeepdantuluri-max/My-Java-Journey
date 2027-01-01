class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        ArrayList <Integer> list = new ArrayList <>();
        HashSet <Integer> d = new HashSet <>();
        int n = nums.length;
        for(int i=0;i<nums.length;i++){
            d.add(nums[i]);
        }
        for(int i=1;i<=n;i++){
            if(d.contains(i)){
                continue;
            }else{
                list.add(i);
            }
        }
        return list;
    }
}