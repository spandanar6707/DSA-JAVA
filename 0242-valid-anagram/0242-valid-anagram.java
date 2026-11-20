class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        Map<Character,Integer> Scount = new HashMap<>();
        Map<Character,Integer> Tcount = new HashMap<>();
        
        for(char ch : s.toCharArray()){
            Scount.put(ch,Scount.getOrDefault(ch,0)+1);
        }
        for(char ch : t.toCharArray()){
            Tcount.put(ch,Tcount.getOrDefault(ch,0)+1);
        }
        return Scount.equals(Tcount);
    }
}