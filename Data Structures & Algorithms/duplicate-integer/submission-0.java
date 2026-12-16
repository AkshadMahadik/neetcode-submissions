class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> pl=new HashSet<>();
        for(int i:nums){
            if(!pl.add(i)){
                return true;
            }
        }
        return false;
    }
}