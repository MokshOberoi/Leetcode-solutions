class Solution {
    public int[] sortedSquares(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        int res[] = new int[nums.length];
        int k = nums.length-1;
        while(left<=right){
            int leftsq = nums[left]*nums[left];
            int rightsq = nums[right]*nums[right];
            if(leftsq > rightsq){
                res[k] = leftsq;
                left++;
            } else {
                res[k] = rightsq;
                right--;
            }
            k--;
        }
        return res;
    }
}