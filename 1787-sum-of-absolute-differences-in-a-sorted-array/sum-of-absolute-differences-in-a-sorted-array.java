class Solution {
    public int[] getSumAbsoluteDifferences(int[] arr) {
        int sum=0;
        for(int a:arr) sum+=a;
        int res[]=new int[arr.length];
        int l=0,r=sum;
        for(int i=0;i<arr.length;i++)
        {
            int cur=arr[i];
            r-=cur;
            res[i]=cur * i - l + r - cur * (arr.length - i -1);
            l+=cur;
        }
        return res;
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