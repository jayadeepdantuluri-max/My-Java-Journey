class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap <Character,Integer> d = new HashMap <>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(d.containsKey(ch)){
                d.put(ch,d.get(ch)+1);
            }else{
                d.put(ch,1);
            }
        }
        
        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            if(d.containsKey(ch)){
                d.put(ch,d.get(ch)-1);
            }else{
                d.put(ch,-1);
            }
        }
        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            if(d.get(ch)!=0){
                return false;
            }
        }
        return true;
    }
}
