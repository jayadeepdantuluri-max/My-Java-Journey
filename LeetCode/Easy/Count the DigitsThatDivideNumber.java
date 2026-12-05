import java.util.Scanner;

class Solution {
    public int countDigits(int num) {
        int count = 0;
        int temp=num;
        while(num>0){
            int rem = num%10;
            if(temp%rem==0){
                count++;
            }
            num/=10;
        }
        return count;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        Solution sol = new Solution();
        int res = sol.countDigits(num);
        System.out.println(res);
    }
}