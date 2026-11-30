/**
 * Question 37: Number of pairs with sum equal to K
 * Description: Given array of N integers and K, find number of pairs whose sum is equal to K
 */

import java.util.*;

public class PairSumCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int[] arr = {2, 4, 6, 8, 10};
        int k = 12;

        
        int required,pairs=0;
        for(int i=0;i<=arr.length-2;i++){
            required = k - arr[i];
            for(int j=i+1;j<=arr.length-1;j++){
                if(arr[j]==required){
                    pairs++;
                }
            }
        }

        System.out.print("Pairs = "+pairs);
        sc.close();
    }
}
