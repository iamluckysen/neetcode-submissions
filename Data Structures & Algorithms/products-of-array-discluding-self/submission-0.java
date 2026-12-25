class Solution {
    
    public int[] productExceptSelf(int[] arr) {


        int[] res = new int[arr.length];

        int pre =1;

        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                pre = pre * arr[i-1];
            }
            res[i] =  pre;
        }

        int post = 1;
        for (int i = arr.length-1 ; i >=0; i--) {
            if (i < arr.length - 1) {
                post = post * arr[i+1];
            }
            res[i] =  res[i] * post;

        }
        return res;

    }
}  
