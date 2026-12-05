class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(even(nums[i])){
                count++;
            }
        }
    return count;
    }
        int digits(int num){
        if(num==0){
            return 1;
        }
        if(num<0){
            num*=-1;
        }
        int digits=0;
        while(num>0){
            digits++;
            num /= 10;
        }
        return digits;          
    }

            boolean even(int num){
                int numberofdigits=digits(num);
                if(numberofdigits%2==0){
                    return true;
                }
            return false;
        }
    }