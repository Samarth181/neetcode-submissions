class Solution {
    public int maxArea(int[] heights) {
        int start = 0;
        int end = heights.length - 1;
        int max = 0;
        while(start < end){
            int currentmin = Math.min(heights[start], heights[end]);
            int water = currentmin * (end - start);
            max = Math.max(max, water);
            if(heights[start] > heights[end]){
                end--;
            }else{
                start++;
            }
        }
        return max;
    }
}
