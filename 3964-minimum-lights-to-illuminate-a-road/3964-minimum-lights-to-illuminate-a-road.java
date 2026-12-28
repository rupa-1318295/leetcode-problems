class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                diff[r + 1]--;
            }
        }

        int added = 0;
        int cover = 0;
        int i = 0;

        while (i < n) {
            cover += diff[i];
            if (cover > 0) {
                i++;
            } else {
                // Install an additional bulb at pos = min(n - 1, i + 1).
                // It illuminates [i, min(n - 1, i + 2)].
                added++;
                int rightEnd = Math.min(n - 1, i + 2);
                // Any existing light intervals starting inside [i + 1, rightEnd]
                // still contribute to `cover` once we pass their right ends.
                for (int k = i + 1; k <= rightEnd; k++) {
                    cover += diff[k];
                }
                i = rightEnd + 1;
            }
        }

        return added;
    }
}