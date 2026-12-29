class Solution {
    public int findKthLargest(int[] nums, int k) {
        int low = 0;
        int high = nums.length - 1;
        
        int ans = find(nums, low, high, nums.length - k);

        return ans;
        
    }

    public static int find(int[] nums, int low, int high, int k){
        while(low <= high){

            int p = partition(nums, low, high);

            if(p == k){
                return nums[p];
            }

            else if(p < k){
                low = p + 1;
            }

            else if(p > k){
                high = p - 1;
            }
        }

        return -1;

    }

    public static int partition(int[] nums, int low, int high){
        int pivot = nums[low];
        int i = low + 1;
        int j = high;

        while(i <= j){

            while(i <= high && nums[i] < pivot){
                i++;
            }

            while(j > low && nums[j] >= pivot){
                j--;
            }

            if(i < j){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        int temp = nums[low];
        nums[low] = nums[j];
        nums[j] = temp;

        return j;

    }
}