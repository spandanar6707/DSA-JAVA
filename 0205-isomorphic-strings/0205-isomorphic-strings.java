import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) return false;

        Map<Character, Character> sToT = new HashMap<>();
        Map<Character, Character> tToS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);

            if (sToT.containsKey(a) && sToT.get(a) != b) {
                return false;   // a already maps to a different letter
            }
            if (tToS.containsKey(b) && tToS.get(b) != a) {
                return false;   // b is already taken by a different letter
            }

            sToT.put(a, b);
            tToS.put(b, a);
        }
        return true;
    }
}