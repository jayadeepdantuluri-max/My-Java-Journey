class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList<Boolean> result = new ArrayList<>();
        int max = max(candies);
        for(int i=0;i<candies.length;i++){
            
            if ( candies[i]+extraCandies >= max ) {
                result.add(true);
            }else{
            result.add(false);
            }
        }
        return result;
    }


    int max(int[] arr){
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }


}