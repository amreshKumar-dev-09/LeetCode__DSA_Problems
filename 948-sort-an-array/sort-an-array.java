class Solution {
    public int[] sortArray(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        sort(nums, low, high);

        return nums;
    }

    public static void sort(int[] nums, int low, int high){
        if(low >= high){
            return;
        }

        int mid = (low + high) / 2;

        sort(nums, low, mid);
        sort(nums, mid + 1, high);
        merge(nums, low, high, mid);
    }

    public static void merge(int[] nums, int low, int high, int mid){
        int left = low; 
        int right = mid + 1;

        ArrayList<Integer> list = new ArrayList<>();

        while(left <= mid && right <= high){

            if(nums[left] <= nums[right]){
                list.add(nums[left]);
                left++;
            }
            else{
                list.add(nums[right]);
                right++;
            }
        }

        while(left <= mid){
            list.add(nums[left]);
            left++;
        }

        while(right <= high){
            list.add(nums[right]);
            right++;
        }

        for(int i = low; i <= high; i++){
            nums[i] = list.get(i - low);
        }
    }
}