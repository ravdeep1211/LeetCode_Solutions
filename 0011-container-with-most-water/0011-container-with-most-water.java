class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int l=0,r=n-1;
        int a=0;

        while(l<r){
            int h=Math.min(height[l],height[r]);
            int w=r-l;
            int ar= h*w;
            a=Math.max(ar,a);
            if(height[l]<height[r])l++;
            else r--;
        }
        return a;
    }
}