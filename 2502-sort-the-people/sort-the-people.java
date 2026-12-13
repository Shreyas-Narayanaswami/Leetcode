class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        Map<Integer,String> mp = new TreeMap<>((a,b) -> b-a);
        for(int i=0; i<heights.length; i++){
            mp.put(heights[i] , names[i]);
        }
        int i = 0;
        for(String s:mp.values()){
            names[i++] = s;
        }
        return names;
    }
}