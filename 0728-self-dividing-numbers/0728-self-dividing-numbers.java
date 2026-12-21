class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            if (isSelfDividing(i)) {
                list.add(i);
            }
        }
        return list;
    }

    boolean isSelfDividing(int n) {
        int temp=n;
        int count = 0;
        int mc = 0;
        while (n > 0) {
            int rem = n % 10;
            if (rem!=0 && temp % rem == 0) {
                mc++;
            }
            count++;
            n /= 10;
        }
        if (count == mc) {
            return true;
        }
        return false;
    }
}