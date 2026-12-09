

class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int A = 0, B = 0;
        for (int x : nums) {
            B += x;
        }

        int[] ans = new int[n];
        int i = 0;
        for (int x : nums) {
            ans[i] = (2 * i - n) * x + B - A;
            A += x;
            B -= x;
            i++;
        }
        return ans;
    }
}













// class Solution {
//     public int[] getSumAbsoluteDifferences(int[] nums) {

//         int n=nums.length;
//         int[] sum =new int[n];
 
//         for (int i=0;i<n;i++){  
//              int arr=0;
//             for (int j=0;j<n;j++){
//                 if(nums[j]==nums[i]) continue;
//                 else arr+=Math.abs(nums[i]-nums[j]);  
//             }
//             sum[i]=arr;
//         }
//         return sum;
//     }
// }