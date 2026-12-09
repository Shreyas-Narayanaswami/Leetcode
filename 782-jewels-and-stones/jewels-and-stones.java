class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashSet<Character> set=new HashSet<>();
        int count=0;
        for(int i=0;i<jewels.length();i++){
             char chi=jewels.charAt(i);
            for(int j=0;j<stones.length();j++){
                   char ch=stones.charAt(j);
                    if(chi==ch) count++; 
                       
            }
        }
        
        return count;
    }
}