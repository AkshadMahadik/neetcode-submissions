class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] sol = new int[nums.length];
        int mul = 1;
        int zeroCount=0;
        int zeroPos = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                zeroCount++;
                zeroPos=i;
            } else {
                mul *= nums[i];
            }
        }
        if (zeroCount>1){
            return sol;
        }else if(zeroCount==1){
            sol[zeroPos]=mul;
        } else {
            for (int j = 0; j < nums.length; j++) {
                sol[j] = mul/nums[j];
            }
        }

        return sol;
    }
}
