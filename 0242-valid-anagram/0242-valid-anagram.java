class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap <Character,Integer> d = new HashMap <>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(d.containsKey(ch)){
                d.put(ch,d.get(ch)+1);
            }else{
                d.put(ch,1);
            }
        }
        HashMap <Character,Integer> e = new HashMap <>();
        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            if(e.containsKey(ch)){
                e.put(ch,e.get(ch)+1);
            }else{
                e.put(ch,1);
            }
        }
        return d.equals(e);

    }
}