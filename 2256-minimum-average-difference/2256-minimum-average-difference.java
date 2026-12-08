class Solution {
    public int minimumAverageDifference(int[] nums) {

        long[] arr1 = new long[nums.length];
        long[] arr2 = new long[nums.length];

        arr1[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            arr1[i] = arr1[i - 1] + nums[i];
        }

        arr2[nums.length - 1] = 0;

        if (nums.length > 1) {
            arr2[nums.length - 2] = nums[nums.length - 1];
        }

        for (int i = nums.length - 3; i >= 0; i--) {
            arr2[i] = arr2[i + 1] + nums[i + 1];
        }

        long min = Long.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < nums.length - 1; i++) {

            long leftAvg = arr1[i] / (i + 1);
            long rightAvg = arr2[i] / (nums.length - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                index = i;
            }
        }

        long lastDiff = arr1[nums.length - 1] / nums.length;

        if (lastDiff < min) {
            index = nums.length - 1;
        }

        return index;
    }
}