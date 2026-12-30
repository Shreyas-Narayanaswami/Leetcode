class Solution {
    public int[] sortedSquares(int[] arr) {
      int[] nums=new int[arr.length];
        int left=0;
        int right=arr.length-1;
        int index=arr.length-1;

        while(left<=right){
            int res1=arr[left] * arr[left];
            int res2=arr[right]*arr[right];

            if(res1 > res2){
                nums[index]=res1;
               left++;
            }  
            else {
            nums[index]=res2;
            right--;
            } 
            index--;
        }
         return  nums;
}
}