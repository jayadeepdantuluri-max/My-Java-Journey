class Solution {
    public char repeatedCharacter(String s) {
        LinkedHashMap <Character,Integer> freq = new LinkedHashMap <>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(freq.containsKey(ch)){
                freq.put(ch,freq.get(ch)+1);
            }else{
                freq.put(ch,1);
            }
            if(freq.get(ch)==2) return ch;
        }
        return 'a';
        
    }
}