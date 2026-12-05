class Solution {
    public int largestAltitude(int[] gain) {
        int k=gain.length;
        int[] arr = new int[k+1];
        for(int i=0;i<arr.length;i++){
            if(i==0){
                arr[i]=0;
            }else{
                arr[i]=gain[i-1]+arr[i-1];
            }
        }
        return max(arr);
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