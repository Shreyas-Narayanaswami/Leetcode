class Solution {
    public int mostWordsFound(String[] sentences) {
        int count =0;
        for (int i=0;i<sentences.length;i++){
            String word=sentences[i];
            String[] str=word.split(" ");
            if(count<=str.length){
                count=str.length;
            }
             
             
        }
        return count;
    }
}