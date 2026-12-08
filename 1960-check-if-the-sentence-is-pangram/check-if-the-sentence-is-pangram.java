class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean[] arr = new boolean[26];
        for(char c = 'a'; c <= 'z'; c++){
            if(sentence.indexOf(c) == -1){
                return false;
            }
        }
        return true;

    }
}

// class Solution {
//     public boolean checkIfPangram(String sentence) {
//         if(sentence.length()<26) return false;

//         int[] freq=new int[26];
//         for (int i=0;i<sentence.length();i++){
//             char ch =sentence.charAt(i);
//             freq[ch-97]=freq[ch-97]+1;

//         }
//         for (int i=0;i<freq.length;i++){
//         if(freq[i]==0){
//             return false;
//         }
//           }
//         return true;
//     }
// }