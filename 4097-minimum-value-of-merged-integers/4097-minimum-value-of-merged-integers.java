class Solution {
    public int minMergedInteger(int[] nums) {
        int min=Integer.MAX_VALUE;
        int n=nums.length;
        for(int i=0;i<n-1;i+=2){
            StringBuilder s=new StringBuilder();
            s.append(nums[i]);
            s.append(nums[i+1]);
            int value=Integer.parseInt(s.toString());
            min=Math.min(min,value);
        }
        return min;
    }
}