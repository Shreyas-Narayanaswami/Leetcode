class Solution {
    public int countPrimes(int n) {
         if (n <= 2) {
            return 0;
        }
        int count=0;
        boolean[] isPrime=new boolean[n+1];
        Arrays.fill(isPrime,true);
        for(int i=2;i <=(int)Math.sqrt(n);i++){
            if(isPrime[i]){ // if it is true 
                for(int j=i*i;j<=n;j+=i){
                // 2*2=4   ---     4+2=6;
                isPrime[j]=false;
                } 
            }
        }
            for(int i=2;i<n;i++){
                if(isPrime[i]) count++;
            }
            return count;
    }
}