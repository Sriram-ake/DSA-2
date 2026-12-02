class Solution {
    public int[] findErrorNums(int[] nums) {
        int n=nums.length;
        int sum=0;
        int tot=0;
        int[] cnt=new int[n+1];
        for(int i=0;i<n;i++) {
            cnt[nums[i]]++;
        }
        for(int i=1;i<=n;i++) {
            if(cnt[i]==2) {
                sum=i;
            }
            else if(cnt[i]==0) {
                tot=i;
            }
        }
        return new int[]{sum,tot};
    }
}