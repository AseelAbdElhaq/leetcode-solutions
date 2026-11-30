class Solution {
    public boolean isPalindrome(String s) {
    
            int right = s.length()-1;
            int left = 0 ;
            while (right>left){
                if (Character.isLetterOrDigit(s.charAt(left)) && Character.isLetterOrDigit(s.charAt(right)) ){
                    if (Character.toLowerCase(s.charAt(left))==Character.toLowerCase(s.charAt(right))){
                    ++left;
                    --right;
                }
                else {
                    return false;
                }
                }
                else if (!Character.isLetterOrDigit(s.charAt(left)) && Character.isLetterOrDigit(s.charAt(right))){
                    ++left;

                }
                else if (Character.isLetterOrDigit(s.charAt(left)) && !Character.isLetterOrDigit(s.charAt(right))){
                    --right;

                }
                  else {
                     ++left;
                    --right;
                }
                
                
            }
            return true ;
        }
    }
