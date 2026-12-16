class Solution {
    public int alternateDigitSum(int n) {
        ArrayList <Integer> list = new ArrayList <>();

        while(n!=0){
            int rem=n%10;
            list.add(rem);
            n/=10;
            
        }
        Collections.reverse(list);
        int sum=0;
        for(int i=0;i<list.size();i=i+2){
            sum=sum+list.get(i);
        }
        for(int i=1;i<list.size();i=i+2){
            sum=sum-list.get(i);
        }
        return sum;
    }
}