class Solution {
    public boolean rotateString(String s, String goal) {
       String a=s+s;
        if(s.length()==goal.length()){
            if (a.contains(goal)){
            return true;
        }
        }
         
        return false;
    }
}