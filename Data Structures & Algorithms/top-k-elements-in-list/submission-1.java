class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        if (nums.length == 1 && k==1) {
            return new int[] {nums[0]};
        }

        Arrays.sort(nums);
        ArrayList<Integer> list = new ArrayList<>();

        int cnt = 1;

        for (int i = 1;i < nums.length;i++) {
            if (nums[i] == nums[i-1]) {
                cnt++;
            }

            else {
                cnt = 1;
            }

            if (cnt >= k) {

                if (list.size() == 0) {
                    list.add(nums[i-1]);
                }

                if (list.size() != 0 && list.getLast() != nums[i-1]) {
                    list.add(nums[i-1]);
                }
            }
        }

        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}
