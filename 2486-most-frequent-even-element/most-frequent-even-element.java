class Solution {
    public int mostFrequentEven(int[] nums) 
    {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            if(num % 2==0){
                 map.put(num, map.getOrDefault(num, 0) + 1);
            }
            
        }
        int maxFreq = 0;
        int result = -1;
       for(Map.Entry<Integer,Integer> entry:map.entrySet()){
               int val=entry.getKey();
               int count =entry.getValue(); 

                if (count > maxFreq || (count == maxFreq && val < result)) {
                maxFreq = count;
                result = val;
            }
            }
       
        return result;
    }
}