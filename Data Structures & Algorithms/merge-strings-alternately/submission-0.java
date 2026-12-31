class Solution {
    public String mergeAlternately(String word1, String word2) {
        int newLength = word1.length() + word2.length();
        int min = Math.min(word1.length(), word2.length());
        char[] arr = new char[newLength];
        int j = 0;
        int k = 0;
        for(int i = 0; i < 2 * min; i += 2){
            arr[i] = word1.charAt(j++);
            arr[i+1] = word2.charAt(k++);
        }
        int newMin = 2 * min;
        while(j < word2.length()){
            arr[newMin++] = word2.charAt(j++);
        }
        while(k < word1.length()){
            arr[newMin++] = word1.charAt(k++);
        }
        return new String(arr);
    }
}