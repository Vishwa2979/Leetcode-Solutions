class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int r = findMax(piles, 0);
        return binarySearch(piles,h,1,r);
    }

    private int binarySearch(int[] piles, int h, int l, int r) {
        if (l>r) {
            return l;
        }

        int m=l+(r-l)/2;
        long hrs=totalHours(piles, m, 0);

        if (hrs<=h) {
            return binarySearch(piles,h,l,m-1);
        } else {
            return binarySearch(piles, h,m+1,r);
        }
    }

    private long totalHours(int[] piles, int k, int idx) {
        if (idx == piles.length) {
            return 0;
        }
        return (long) (piles[idx] + k - 1) / k + totalHours(piles, k, idx + 1);
    }

    private int findMax(int[] piles, int idx) {
        if (idx == piles.length - 1) {
            return piles[idx];
        }
        int nextMax = findMax(piles, idx + 1);
        return piles[idx] > nextMax ? piles[idx] : nextMax;
    }
}