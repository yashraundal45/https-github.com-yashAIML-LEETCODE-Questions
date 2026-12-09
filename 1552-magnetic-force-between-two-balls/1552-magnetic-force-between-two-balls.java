class Solution {
    public boolean isPossible(int[] position, int mid, int m) {
        int prev = position[0];
        int placed = 1;
        for (int i = 1; i < position.length; i++) {
            if (prev + mid <= position[i]) {
                prev = position[i];
                placed++;
            }
        }
        return placed >= m;
    }

    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);

        int low = 1;
        int high = position[position.length - 1] - position[0];
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (isPossible(position, mid, m)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
}