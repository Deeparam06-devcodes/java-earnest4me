class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n= nums.length;
        int[] leftSum= new int[nums.length];
        int[] rightSum= new int[nums.length];
        int[] answer= new int[n];
        for(int i=1; i<n;i++){
            leftSum[i] = leftSum[i-1] +nums[i-1]; //PrefixSum-based
        }
        for(int i=n-2; i>=0; i--){
            rightSum[i]= rightSum[i+1]+nums[i+1];//SuufixSum-based
        }
        for(int i=0; i<n; i++){
            answer[i]=Math.abs(leftSum[i] - rightSum[i]);
        }
        return answer;
    }
}