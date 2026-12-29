class Solution {
   public  boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left<right){
            while (!isAlphanumeric(s.charAt(left)) && left<right){
                left++;
            }
            while (!isAlphanumeric(s.charAt(right))  && right>left){
                right--;
            }

            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
    return false;
}

            left++;
            right--;
        }
        return  true;

    }

 public boolean isAlphanumeric(char c) {
        return ((c >= 'a' && c <= 'z')
         || (c>='0' && c<='9')
        || (c >= 'A' && c <= 'Z'));


    }
}
