class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        int[] visited = new int[nums2.length];

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < nums1.length; i++){
            for(int j = 0; j < nums2.length; j++){

                if(nums1[i] == nums2[j] && visited[j] == 0 && !list.contains(nums1[i])){
                    list.add(nums1[i]);
                    visited[j] = 1;
                    break;
                }

            }

        }

        int[] ans = new int[list.size()];

        for(int i = 0; i < ans.length; i++){
                int val = list.get(i);
                ans[i] = val;
            }

        return ans;

    }
}