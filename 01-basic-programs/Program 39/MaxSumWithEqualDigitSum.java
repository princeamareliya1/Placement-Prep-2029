/**
 * Question 39: Max value of nums[i] + nums[j] with equal digit sums
 * Description: Find maximum value of nums[i] + nums[j] such that sum of digits of nums[i] equals nums[j]
 */

import java.util.*;

public class MaxSumWithEqualDigitSum {
    int sumOfDigit(int n){
        int a,sum=0;
        while(n!=0){
            a = n%10;
            sum += a;
            n /= 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MaxSumWithEqualDigitSum f = new MaxSumWithEqualDigitSum();

        int[] nums = {10, 21, 32, 43};
        int s1=0,s2=0,max=-1;

        for(int i=0;i<nums.length;i++){
            s1 = f.sumOfDigit(nums[i]);
            for(int j=i+1;j<nums.length;j++){
                s2 = f.sumOfDigit(nums[j]);
                if(s1==s2 && max<nums[i]+nums[j]){
                    max = nums[i]+nums[j];
                }
            }
        }
        System.out.println(max);

        sc.close();
    }
}
