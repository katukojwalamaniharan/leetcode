class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        return String.valueOf(x).equals(new StringBuilder(String.valueOf(x)).reverse().toString());
    }
}