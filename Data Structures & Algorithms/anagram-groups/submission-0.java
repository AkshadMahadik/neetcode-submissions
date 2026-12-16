class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> track=new HashMap<>();
        for(int i = 0;i<strs.length;i++){
            char[] s=strs[i].toCharArray(); 
            Arrays.sort(s);
            String p= new String(s);
            track.computeIfAbsent(p,k->new ArrayList<>()).add(strs[i]);
        }
        return new ArrayList<>(track.values());
    }
}
