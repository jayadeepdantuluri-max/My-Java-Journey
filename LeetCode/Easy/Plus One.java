class Solution {
    public int[] plusOne(int[] digits) {
        int n=digits.length-1;
        ArrayList<Integer> list = new ArrayList<>();
        
        int k=1;
        while(n>=0 || k>0){
            if(n>=0){
                k=k+digits[n];
                n--;
            }
            list.add(k%10);
            k=k/10;
        }
        Collections.reverse(list);
        int [] arr = new int[list.size()];
        for(int i=0;i<list.size();i++){
            arr[i]=list.get(i);
        }
        return arr;
    }
}