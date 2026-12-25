class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n==0) return false;
        while(n!=1){//16
            if(n % 2==0){
                n=n/2;//8,4,1
                
            }
            else return false;

        }
        return true;
    }
}