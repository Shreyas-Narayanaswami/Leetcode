class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int n=nums.length;
        int []ans=new int[n];
        int even=0;
        int odd=1;
        for(int i =0;i<nums.length;i++){
            if (nums[i]%2==0){
                ans[even]=nums[i];
                even+=2;

            }
            else{
                ans [odd]=nums[i];
                odd+=2;
            }
        }
    return ans;

        
    }
}


// class Solution {
//     public int[] sortArrayByParityII(int[] nums) {
//       int n = nums.length;  
//       int i = 0;
//       int j = 1; 
//         while (i < n && j < n) {
//             if(nums[i] % 2 == 0) i+=2;
//             else if (nums[j] % 2 == 1) j+=2;
//             else {
//                 int temp = nums[i];
//                 nums[i] = nums[j];
//                 nums[j] = temp;
//                 i += 2;
//                 j += 2;
//             }
//         }
//         return nums;
//     }
// }