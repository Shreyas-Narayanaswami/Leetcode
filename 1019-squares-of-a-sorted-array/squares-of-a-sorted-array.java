class Solution {
    public int[] sortedSquares(int[] arr) {
        int n=arr.length;
        for(int i=0;i<n;i++){
            int m=Math.abs(arr[i]);
            System.out.println(m);
            arr[i]=m*m;

        }
        Arrays.sort(arr);
        return arr;
    }
}