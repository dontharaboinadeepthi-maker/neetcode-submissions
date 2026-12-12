class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        for(int i = 0;i<s.length()/2;i++){
            char a = s.charAt(i);
            char b = s.charAt(s.length()-1-i);

            if(a!=b){
                return false;
            }

        }
        return true;
    }
}
