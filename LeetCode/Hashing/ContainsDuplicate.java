// Problem : Contains duplicate (#217)
// Idea : For each number check whetherit contains in HashMap, if yes return true otherwise add in HashMap

import java.util.*;

public class ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums) {
        HashMap<Integer, Integer> m = new HashMap<>();

        for(int i = 0 ; i<nums.length ; i++) {
            int a = nums[i];
            if(m.containsKey(a)) {
                return true;
            }
            m.put(a,i);
        }
        return false;
    }

    public static void main(String args[]) {
    int nums[] = {1, 2, 3, 1};

    System.out.println(containsDuplicate(nums));
}
}