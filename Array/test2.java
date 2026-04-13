package Array;

public class test2 {
    public boolean containsDuplicate(int[] nums) {
        int n = nums.length;

        for(int left = 0; left <n-1; left++){
            for(int right =left+1;right<n;right++){
                if(nums[left]==nums[right]){
                    return true;
                }

            }


        }
        return false;

    }

    public static void main(String[] args) {

    }

}
