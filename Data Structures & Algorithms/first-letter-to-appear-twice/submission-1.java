class Solution {
    public char repeatedCharacter(String s) {
        char ch = 'a';
        Map<Character, Integer> mp = new HashMap<>();
        for(char c : s.toCharArray()){
            if(mp.containsKey(c) && mp.get(c) == 1){
                return c;
            }
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }
        return ch;
    }
}
