class Solution {
    public int[] sortedSquares(int[] nums) {
      int n = nums.length ; 
      int ans[]= new int[n];
      int right = n-1;
      int left = 0;
      int idx = n-1;

     while(left <= right){
        int l = nums[left]*nums[left];
        int r = nums[right]*nums[right];

        if(l>r){
            ans[idx] = l; 
            left++;
        }else{
            ans[idx] = r;
            right--;
        }
        idx--;
     } 
     return ans;
    }
}