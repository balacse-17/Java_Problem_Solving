package Day4;

import java.util.HashMap;

    public class ValidAnagram {
        public static boolean isAnagram(String s, String t) {
        int slen = s.length()-1;
        int tlen = t.length()-1;
        if(slen!=tlen){
            return false;
        }
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();
        for(int i=0;i<=slen;i++){
            map1.put(s.charAt(i),map1.getOrDefault(s.charAt(i),0)+1);
            map2.put(t.charAt(i),map2.getOrDefault(t.charAt(i),0)+1);
        }
        return map1.equals(map2);
    }
}
