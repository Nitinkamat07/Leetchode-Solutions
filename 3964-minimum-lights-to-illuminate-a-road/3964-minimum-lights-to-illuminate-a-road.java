class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark the coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Calculate illumination using prefix sum
        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }

        int count = 0;
        int i = 0;

        // Greedily illuminate uncovered positions
        while (i < n) {
            if (diff[i] > 0) {
                i++;
            } else {
                count++;
                i += 3;
            }
        }

        return count;
    }
}