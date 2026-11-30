/**
 * Question 36: Rearrange digits to minimize value without leading zeros
 * Description: Rearrange digits of num such that its value is minimized without leading zeros
 */

import java.util.*;

public class MinimizeNumberRearrangeDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        int digits = 0,temp=n,a,p=0,t1,t2=0;
        while(n!=0){
            n/=10;
            digits++;
        }
        n=temp;
        int[] arr = new int[digits];
        while(n!=0){
            a = n%10;
            arr[p++] = a;
            n/=10;
        }
        n=temp;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                t1 = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = t1;
                i=-1;
            }
        }
        p=0;
        while(arr[0]==0){
            if(arr[p]==0){
                p++;
            }else{
                arr[0] = arr[p];
                arr[p] = 0;
            }
        }
        for(int i=0;i<arr.length;i++){
            t2 = t2*10 + arr[i];
        }

        System.out.print(n+" = "+t2);
        sc.close();
    }
}
