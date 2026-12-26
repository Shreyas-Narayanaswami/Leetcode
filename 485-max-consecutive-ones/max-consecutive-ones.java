class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       int maxNum=0,count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                count++;
            }else{
                maxNum=Math.max(maxNum,count);
                count=nums[i];
                
            }

        }
         maxNum=Math.max(maxNum,count);
        return maxNum;
    }
}