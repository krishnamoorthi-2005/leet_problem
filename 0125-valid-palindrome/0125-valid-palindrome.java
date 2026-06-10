class Solution {
    public boolean isPalindrome(String s) {
        String clean = s.trim().toLowerCase();
        StringBuffer sb= new StringBuffer(clean.length());
        
        for(int i=0;i < clean.length();i++){
            char ch =clean.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                sb.append(ch);
            }
        }
        String org = sb.toString();
        String rev = sb.reverse().toString();
        return org.equals(rev);
    }
}