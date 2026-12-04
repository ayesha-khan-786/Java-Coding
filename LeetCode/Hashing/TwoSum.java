// Problem : Two Sum (#1)
// Idea : For each number, find the number : second = target - first.
//          If the HashMap already has that number , I found the pair, so return both indexes.
//          If not, store the current number and its index 
// Time : O(n)      Space : O(n)

import java.util.*;

public class TwoSum {
        public static int[] twoSum(int nums[], int target) {
            HashMap<Integer, Integer> m = new HashMap<>();
            int arr[] = new int[2];

            for(int i=0 ; i<nums.length ; i++) {
                int first = nums[i];
                int second = target - first;

                if(m.containsKey(second)) {
                    arr[0] = m.get(second);
                    arr[1] = i;
                    break;
                }
                m.put(first,i);
            }
            return arr;
        }
        
public static void main(String args[]) {
    int nums[] = {2, 7, 11, 15};
    int target = 9;

    System.out.println(Arrays.toString(twoSum(nums, target)));
}
}