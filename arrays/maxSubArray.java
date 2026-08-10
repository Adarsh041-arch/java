package arrays;

import java.util.Arrays;

class MaxSubArray {

    public void maxSubArrayKadane(int[] nums) {

        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;

        int start = 0;
        int end = 0;
        int tempStart = 0;

        for (int i = 0; i < nums.length; i++) {

            currentSum += nums[i];

            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }

            if (currentSum < 0) {
                currentSum = 0;
                tempStart = i + 1;
            }
        }

        System.out.println("Max Sum = " + maxSum);
        System.out.println("Start = " + start + ", End = " + end);
        System.out.println(Arrays.toString(
                Arrays.copyOfRange(nums, start, end + 1)));
    }

    public static void main(String[] args) {
        MaxSubArray mx = new MaxSubArray();

        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};

        mx.maxSubArrayKadane(nums);
    }
}