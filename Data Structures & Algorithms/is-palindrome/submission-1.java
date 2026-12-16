class Solution {
    public boolean isPalindrome(String s) {
        String clear=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        int left=0;
        int right=clear.length()-1;
        while(left<right){
            // System.out.println("s len= "+ s + "clear len = "+ clear );
            // System.out.println(s.charAt(left)+ "  " +s.charAt(right));
            if(clear.charAt(left)!=clear.charAt(right)){
                return false;
            }else{
                left++;
                right--;
            }
        }
        return true;
    }
}
