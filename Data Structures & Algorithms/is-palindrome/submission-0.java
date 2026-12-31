class Solution {
    public boolean isPalindrome(String s) {
        String n = s.toLowerCase();
        String g = n.replaceAll("[^a-z0-9]", "");
        int start = 0;
        int end = g.length() - 1;
        while(start < end){
            if(g.charAt(start) != g.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}