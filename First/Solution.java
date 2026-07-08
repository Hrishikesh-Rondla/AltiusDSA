import java.util.*;

class Solution {
    public static int search(int[] nums, int target) {
        int l=0;int r=nums.length-1;
        while (l<= r) {
            int mid = l+(r-l)/2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[l] <= nums[mid]) {
                if (nums[l] <= target && target < nums[mid]) {
                    r = mid-1;
                } else {
                    l = mid+1;
                }
            } else {
                if (nums[mid] < target && target <= nums[r]) {
                    l=mid+1;
                } else {
                    r=mid-1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] nums = new int[size];
        for(int i=0;i<size;i++){
            nums[i]=sc.nextInt();
        }
        int target = sc.nextInt();
        System.out.println(search(nums,target));
    }
}