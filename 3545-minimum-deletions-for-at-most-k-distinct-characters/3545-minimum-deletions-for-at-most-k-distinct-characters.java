class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> d = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (d.containsKey(ch)) {
                d.put(ch, d.get(ch) + 1);
            } else {
                d.put(ch, 1);
            }
        }
        ArrayList<Integer> list = new ArrayList<>(d.values());
        Collections.sort(list);
        int count = 0;
        int index = 0;
        if (list.size() <= k) {
            return 0;
        }

        int remove = list.size() - k;

        for (int i = 0; i < remove; i++) {
            count += list.get(i);
        }

        return count;
    }
}
