class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for (int first = 0; first < nums.length - 2; first++) {
            // This fixed value has already been fully explored.
            if (first > 0 && nums[first] == nums[first - 1]) {
                continue;
            }

            int left = first + 1;
            int right = nums.length - 1;

            while (left < right) {
                long sum = (long) nums[first] + nums[left] + nums[right];

                if (sum < 0) {
                    left++;
                } else if (sum > 0) {
                    right--;
                } else {
                    result.add(Arrays.asList(
                        nums[first], nums[left], nums[right]
                    ));

                    left++;
                    right--;

                    // Skip duplicates only after recording this answer.
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
            }
        }

        return result;
    }
}

// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {
//         Arrays.sort(nums);
//         Set<List<Integer>> res = new HashSet<>();

//         int first = 0;
//         int second = 0;
//         while (first < nums.length-2) {
//             int sum = -1 * nums[first];
//             Set<Integer> checker = new HashSet<>();
//             second = first + 1;
//             while (second < nums.length) {
//                 int num = nums[second];
//                 int remain = sum - num;
//                 if (checker.contains(remain)) {
//                     res.add(new ArrayList<>(Arrays.asList(nums[first], num, remain)));
//                 }
//                 checker.add(num);
//                 second++;
//             }
//             first++;
//         }

//         return new ArrayList<>(res);
//     }
// }