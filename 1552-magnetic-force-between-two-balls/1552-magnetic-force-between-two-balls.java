import java.util.Arrays;

class Solution {
    public int maxDistance(int[] position, int m) {
        return aggressiveCows(position, m);
    }

    boolean canPlace(int arr[], int dist, int totalCows) {
        int countCow = 1;
        int last = arr[0];
        for (int j = 1; j < arr.length; j++) {
            if ((arr[j] - last) >= dist) {
                countCow++;
                last = arr[j];
            }
        }
        if (countCow >= totalCows) return true;
        else return false;
    }

    int aggressiveCows(int arr[], int cows) {
        // Sort it first
        Arrays.sort(arr);
        int min = arr[0];
        int max = arr[arr.length - 1];

        int low = 1;
        int high = max - min;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canPlace(arr, mid, cows) == true) {
                low = mid + 1;
            } else {
                high = mid - 1;  
            }
        }
        return high;
    }
}
