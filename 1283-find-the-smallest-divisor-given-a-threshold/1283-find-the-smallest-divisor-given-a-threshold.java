// 4.3 , -4.3
// floor Moves down (toward -∞) 4, -5
// ceil Moves up (toward +∞) 5 ,-4

// in this problem we consider ceil value
// 4.3 , -4.3
// floor Moves down (toward -∞) 4, -5
// ceil Moves up (toward +∞) 5 ,-4

// in this problem we consider ceil value
// 4.3 , -4.3
// floor Moves down (toward -∞) 4, -5
// ceil Moves up (toward +∞) 5 ,-4

// in this problem we consider ceil value


class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = 0;

        for (int num : nums) {
            high = Math.max(high, num);
        }

        int result = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int sum = 0;

            for (int num : nums) {
                sum += (num + mid - 1) / mid;
            }

            if (sum <= threshold) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return result;
    }
}