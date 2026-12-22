class Solution {
    public int gcd(int a,int b){
        if(a==b) return a;
        if(a>b) return gcd(a-b,a);
        return gcd(a,b-a);
    }
    public int gcdOfOddEvenSums(int n) {
        int evenNum=n*n;
        int oddNum=n*(n+1);
        return gcd(evenNum,oddNum);
    }
}