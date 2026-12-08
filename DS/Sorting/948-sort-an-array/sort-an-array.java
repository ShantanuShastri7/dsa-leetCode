class Solution {
    public int[] sortArray(int[] nums) {
        return helper(nums);
    }

    private int[] helper(int[] nums){
        if(nums.length==1) return nums;

        int mid = (nums.length+1)/2;

        int[] left = helper(Arrays.copyOfRange(nums, 0, mid));
        int[] right = helper(Arrays.copyOfRange(nums, mid, nums.length));

        int[] res = merger(left, right);

        return res;
    }

    private int[] merger(int[] left, int[] right){
        int[] res = new int[left.length+right.length];
        int i=0;
        int leftPointer=0; 
        int rightPointer=0;

        while(leftPointer<left.length && rightPointer<right.length){
            if(left[leftPointer]<=right[rightPointer]){
                res[i++] = left[leftPointer++];
            }else{
                res[i++] = right[rightPointer++];
            }
        }

        while(leftPointer<left.length){
            res[i++] = left[leftPointer++];
        }

        while(rightPointer<right.length){
            res[i++] = right[rightPointer++];
        }

        return res;
    }
}