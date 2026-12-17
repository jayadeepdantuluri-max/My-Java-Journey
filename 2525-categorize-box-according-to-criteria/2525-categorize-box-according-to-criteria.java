class Solution {
    public String categorizeBox(int length, int width, int height, int mass) {
        String ans1 = "0";
        String ans2 = "0";
        String ans = "0";

        long volume = (long) length * width * height;

        if (length >= 10000 || width >= 10000 ||
            height >= 10000 || volume >= 1000000000L) {
            ans1 = "Bulky";
        }

        if (mass >= 100) {
            ans2 = "Heavy";
        }

        if (ans1.equals("Bulky") && ans2.equals("Heavy"))
            ans = "Both";
        else if (!ans1.equals("Bulky") && !ans2.equals("Heavy"))
            ans = "Neither";
        else if (ans1.equals("Bulky"))
            ans = "Bulky";
        else
            ans = "Heavy";

        return ans;
    }
}