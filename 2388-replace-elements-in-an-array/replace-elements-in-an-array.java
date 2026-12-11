class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        int[] index = new int[1000001];

        for (int i = 0; i < nums.length; i++) {
            index[nums[i]] = i;
        }

        for (int i = 0; i < operations.length; i++) {

            int ind = index[operations[i][0]];

            nums[ind] = operations[i][1];

            index[nums[ind]] = ind;
        }

        return nums;
    }
}