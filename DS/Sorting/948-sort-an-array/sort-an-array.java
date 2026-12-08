class Solution {
    public int[] sortArray(int[] nums) {
        return helperQuickSort(nums);
    }

    private int[] helperQuickSort(int[] nums){
        if(nums.length<=1) return nums;

        int pivotIndex =
        java.util.concurrent.ThreadLocalRandom.current().nextInt(nums.length);
        int separator = nums[pivotIndex];
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        int numsOfSeparator = 0;

        for(int i : nums){
            if(i<separator){
                left.add(i);
            }
            if(i>separator){
                right.add(i);
            }
            if(i==separator){
                numsOfSeparator++;
            }
        }

        int[] newLeft = new int[left.size()];
        int[] newRight = new int[right.size()];

        for(int i=0; i<left.size(); i++){
            newLeft[i] = left.get(i);
        }
        for(int i=0; i<right.size(); i++){
            newRight[i] = right.get(i);
        }

        int[] leftRes = helperQuickSort(newLeft);
        int[] rightRes = helperQuickSort(newRight);

        int[] res = new int[nums.length];

        for(int i=0; i<leftRes.length; i++){
            res[i] = leftRes[i];
        }

        for(int i=0; i<numsOfSeparator; i++){
            res[leftRes.length+i] = separator;
        }

        for(int i=0; i<rightRes.length; i++){
            res[leftRes.length+numsOfSeparator+i] = rightRes[i];
        }

        return res;
    }

    private int[] helperMergeSort(int[] nums){
        if(nums.length==1) return nums;

        int mid = (nums.length+1)/2;

        int[] left = helperMergeSort(Arrays.copyOfRange(nums, 0, mid));
        int[] right = helperMergeSort(Arrays.copyOfRange(nums, mid, nums.length));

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