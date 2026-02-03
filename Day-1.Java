/* Question: Trionic Array I
Level : Easy
You are given an integer array nums of length n.
An array is trionic if there exist indices 0 < p < q < n − 1 such that:

nums[0...p] is strictly increasing,
nums[p...q] is strictly decreasing,
nums[q...n − 1] is strictly increasing.
Return true if nums is trionic, otherwise return false.

 

Example 1:

Input: nums = [1,3,5,4,2,6]

Output: true

Explanation:

Pick p = 2, q = 4:

nums[0...2] = [1, 3, 5] is strictly increasing (1 < 3 < 5).
nums[2...4] = [5, 4, 2] is strictly decreasing (5 > 4 > 2).
nums[4...5] = [2, 6] is strictly increasing (2 < 6).
Example 2:

Input: nums = [2,1,3]

Output: false

Explanation:

There is no way to pick p and q to form the required three segments.

 

Constraints:

3 <= n <= 100
-1000 <= nums[i] <= 1000

*/

/* C++ Solution
class Solution {
public:
    bool isTrionic(vector<int>& nums) { 
       int n = nums.size();
       if(n<3) return false;
       int i = 0;
       while(i+1 < n && nums[i] < nums [i+1]){
        i++;
       }
       if( i==0 || i == n-1) return false;
       int p = i;
       while (i+1 < n && nums[i] > nums[i+1]){
        i++;
       }
       if(i== p || i == n-1) return false;
       while(i+1 < n && nums[i] < nums[i+1]){
        i++;
       }

       return i == n-1;
    }
};

Time Complexity - O(N)
*/

class Solution {
    public boolean isTrionic(int[] nums) {
        int n = nums.length;
        if(n < 3) return false;
        int i = 0;
        while(i+1 < n && nums[i] < nums [i+1]){
            i++;
        }
        if( i==0 || i == n-1) return false;
        int p = i;
        while (i+1 < n && nums[i] > nums[i+1]){
            i++;
        }
        if(i== p || i == n-1) return false;
        while(i+1 < n && nums[i] < nums[i+1]){
            i++;
        }
        return i == n-1;
    }
}

// Lesson : Array Access: In Java, we use nums.length for the size of an array.

// Method Signature: The method is inside a class, and common Java naming conventions usually keep parameters as int[] nums.