class Solution {
    public int pivotIndex(int[] nums) {
         
      for(int k=0;k<nums.length;k++){
            int i=k-1,j=k+1;
            int left=0;
            int right=0;
            while(i>=0){
                left+=nums[i];
                i--;
            }
            while(j<nums.length){
                right+=nums[j];
                j++;
            }
           if(left==right){
            return k;
           }   
        }
        return -1;
    }
}