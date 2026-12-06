class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        HashMap<Character, Integer> smap = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            smap.put(ch, smap.getOrDefault(ch,0)+1);
        }

        HashMap<Character, Integer> tmap = new HashMap<>();
        for(int i=0; i<t.length(); i++){
            char ch = t.charAt(i);
            tmap.put(ch, tmap.getOrDefault(ch,0)+1);
        }
        for(char ele: tmap.keySet()){
            int tfreq = tmap.getOrDefault(ele,0);
            int sfreq = smap.getOrDefault(ele,0);
            if(tfreq != sfreq) return false;
        }
        return true;
    }
}