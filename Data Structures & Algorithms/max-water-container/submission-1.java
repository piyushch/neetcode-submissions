class Solution {
    public int maxArea(int[] heights) {
        int l= 0;
        int r=heights.length-1;
        int max=0;
        while (l<r) {
            max=Integer.max(Integer.min(heights[l],heights[r])*(r-l),max);
            if(heights[l]>heights[r]) r--;
            else if (heights[l]<heights[r]) l++;
            else {
                l++;r--;
            }
        }
        return max;
    }
}
