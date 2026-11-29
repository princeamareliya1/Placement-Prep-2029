/**
 * Question 35: Rotate array right by k steps
 * Description: Given an array, rotate array to right by k steps
 */

import java.util.*;

public class RotateArrayRightKSteps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int arr[] = {1, 2, 3, 4, 5};
        int k = 7;
        k = (k%arr.length);

        int[] arr2 = new int[arr.length];
        int t=0;

        for(int i=arr.length-k;i<arr.length;i++){
            arr2[t] = arr[i];
            t++;
        }
        for(int i=0;i<arr.length-k;i++){
            arr2[t] = arr[i];
            t++;
        }
        arr = arr2;

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        
        sc.close();
    }
}
