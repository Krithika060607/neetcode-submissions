class Solution {
    public boolean isPalindrome(String s) {
        int left = 0 ; 
        int right = s.length() - 1;
        while (left < right){
            char cl = s.charAt(left);
            char cr = s.charAt(right);
            if(!Character.isLetterOrDigit(cl)){
                left++;
            }
            else if (!Character.isLetterOrDigit(cr)){
                right--;
            }
            else if(Character.toLowerCase(cr) == Character.toLowerCase(cl)){
                left++;
                right--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}
