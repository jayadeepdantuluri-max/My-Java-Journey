class Solution {
    public int[][] generateMatrix(int n) {
        int[][] arr = new int[n][n];
        int num=1;
        int left=0;
        int right=n-1;
        int top=0;
        int down=n-1;

        while(num<=n*n){
            for(int i=left;i<=right;i++){
                arr[top][i]=num;
                num++;
                }
                top++;

            for(int i=top;i<=down;i++){
                arr[i][right]=num;
                num++;
            }
            right--;

            if(top<=down){
                for(int i=right;i>=left;i--){
                    arr[down][i]=num;
                    num++;
                }
                down--;

            }
            if(left<=right){
                for(int i=down;i>=top;i--){
                    arr[i][left]=num;
                    num++;
                }
                left++;
            }
        }
        return arr;
    }
}