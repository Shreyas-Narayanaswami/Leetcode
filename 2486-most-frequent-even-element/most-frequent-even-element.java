class Solution {
    public int mostFrequentEven(int[] nums) {
       HashMap<Integer,Integer>map=new HashMap<>();
       int ans=-1;
       int maxsum=0;
       for(int num:nums){
           if(num%2==0){
            int count =map.getOrDefault(num,0)+1;
             map.put(num,count);
             if (count > maxsum || (count == maxsum && num < ans)) {
               maxsum=count;
               ans=num;
             }

       } 
    }
    return ans;
}
}