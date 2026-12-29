class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length-1;
        int [] res = new int[n+1];
        for(int i=0;i<n;i++){
            int max=arr[i+1];
            for(int j=i+1;j<=n;j++){
                if(arr[j]>max){
                    max=arr[j];
                }
            }
            res[i]=max;
        }
        res[n]=-1;
        return res;
    }
}