class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        Map<Character, Integer> mp = new HashMap<>();
        Map<Character, Integer> wp = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            mp.put(s.charAt(i), mp.getOrDefault(s.charAt(i), 0) + 1);
            wp.put(t.charAt(i), wp.getOrDefault(t.charAt(i), 0) + 1);
        }
        return mp.equals(wp);

    }
}
