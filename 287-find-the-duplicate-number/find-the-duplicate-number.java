class Solution {
    public int findDuplicate(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for(int n : map.keySet()){
            if(map.get(n) > 1){
                return n;
            }
        }

        return -1;
        
    }
}