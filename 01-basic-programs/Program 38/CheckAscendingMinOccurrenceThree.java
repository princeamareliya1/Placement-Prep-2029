/**
 * Question 38: Check if array is ascending and frequency at least 3
 * Description: Return 1 if array is in ascending order and frequency of each number at least 3, else 0
 */

import java.util.*;

public class CheckAscendingMinOccurrenceThree {
    int CheckFunction(int[] arr){
        int i=0,j=0,temp,count=0,flag=0;
        int[] arr1 = new int[arr.length];
        while(i<arr.length){
            temp = arr[i];
            while(i<arr.length  && temp==arr[i]){
                count++;
                i++;
            }
            arr1[j++] = count;
            count = 0;
        }
        for(i=0;i<j;i++){
            if(arr1[i]<3){
                flag=1;
                break;
            }
        }
        if(flag==1){
            return 0;
        }else{
            return 1;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int[] arr = {1, 1, 1, 2, 2, 2, 3, 3, 3};
        
        CheckAscendingMinOccurrenceThree o = new CheckAscendingMinOccurrenceThree();
        int res = o.CheckFunction(arr);
        System.out.println(res);

        sc.close();
    }
}
