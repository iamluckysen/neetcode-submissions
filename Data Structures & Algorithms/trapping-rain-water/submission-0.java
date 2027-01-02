class Solution {
    public int trap(int[] height) {

           int[] maxLeft = new int[height.length];
           int[] maxRight = new int[height.length];
           int[] minLR = new int[height.length];

           maxLeft[0] = height[0];
           maxRight[height.length - 1] = height[height.length - 1];

           for(int i=1; i<height.length; i++){
               maxLeft[i] = Math.max(maxLeft[i-1], height[i-1]);
           }
           for(int i = height.length-2; i>=0; i--){
               maxRight[i] = Math.max(maxRight[i+1], height[i+1]);
           }
           for(int i=0; i<height.length; i++){
               minLR[i] = Math.min(maxLeft[i], maxRight[i]);
           }
           int res = 0;

           for(int i=0; i<height.length; i++){
               if(height[i] < minLR[i]){
                   res += (minLR[i]-height[i]);
               }
           }
           return res;
       }
}
