class Solution {
    public int mostFrequentEven(int[] nums) {
       HashMap<Integer,Integer>map=new HashMap<>();
       int freq=0;
       int result=-1;
       for(int num:nums){
           if(num%2==0){
            int count =map.getOrDefault(num,0)+1;
            System.out.println(num + " "+ count);
             map.put(num,count);
             if (count > freq || (count == freq && num < result)) {
               freq=count;
               result=num;
                
             }

       } 
    }
    return result;
}
}