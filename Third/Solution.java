import java.util.*;

public class Solution {
    public static int rob(int[] nums){
        int n = nums.length-1;
        int sum1=0,sum2=0;
        for(int i=1;i<n;i+=2){
            sum1 += nums[i-1];
            sum2 += nums[i];
        }
        return Math.max(sum1,sum2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0;i<size;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(rob(arr));
    }
}
