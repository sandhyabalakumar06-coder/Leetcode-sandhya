// Last updated: 12/7/2026, 2:03:24 PM
1class Solution {
2    public int singleNumber(int[] nums) {
3        for(int i=0;i<nums.length;i++){
4            for(int j=i+1;j<nums.length;j++){
5                if(nums[i]==nums[j]){
6                      nums[i]=0;
7                      nums[j]=0;
8                }
9            }
10        }
11        for(int i=0;i<nums.length;i++){
12            if(nums[i]!=0){
13                return nums[i];
14            }
15        }
16        return 0;
17    }
18}