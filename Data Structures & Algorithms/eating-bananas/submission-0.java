class Solution {
    private int canEat(int rate, int[] p) {
        int time = 0;
        for (int i : p) {
            time += Math.ceil((double) i / rate);
        }
        return time;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = Arrays.stream(piles).max().getAsInt();
        int localAns = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canEat(mid, piles) > h) {
                low = mid + 1;
            } else {
                localAns = mid;
                high = mid - 1;
            }
        }
        return localAns;
    }
}