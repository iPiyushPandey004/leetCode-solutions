class Solution {
    public boolean middlePallindrome(int i, int j, String s){
        while(i < j){
            if (s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;

        while(i<j){
            if(s.charAt(i) != s.charAt(j)){
                // 'delete atmost one' logic
                return middlePallindrome(i+1, j, s) || middlePallindrome(i, j-1, s) ;
            }else{
                i++;
                j--;
            }
        }
        return true;
    }
}