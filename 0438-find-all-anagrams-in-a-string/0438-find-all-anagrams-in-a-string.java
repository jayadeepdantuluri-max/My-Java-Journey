class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList <Integer> list = new ArrayList <>();
        HashMap <Character,Integer> d1 = new HashMap <>();
        
        for(int i=0;i<p.length();i++){
            char ch = p.charAt(i);
            if(d1.containsKey(ch)){
                d1.put(ch,d1.get(ch)+1);
            }else{
                d1.put(ch,1);
            }
        }
        
        HashMap <Character,Integer> d2 = new HashMap <>(); 
        int k = p.length();
        int l=0;
        for(int r=0;r<s.length();r++){
            char ch = s.charAt(r);
            if(d2.containsKey(ch)){
                d2.put(ch,d2.get(ch)+1);
            }else{
                d2.put(ch,1);
            }
            if(r-l+1==k){
                if(d1.equals(d2)){
                    list.add(l);
                }
                char rc=s.charAt(l);
                d2.put(rc,d2.get(rc)-1);
                if(d2.get(rc)==0){
                    d2.remove(rc);
                }
                l=l+1;
            }
        }
        return list;
    }
}