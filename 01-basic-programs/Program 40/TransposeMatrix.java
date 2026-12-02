
/**
 * Question 40: Transpose of 2D Matrix
 * Description: WAP to find Transpose of a 2D Matrix
 */

import java.util.*;

public class TransposeMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = {
                { 1, 2},
                { 4, 5}
        };

        int temp;

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr[0].length;j++){
                temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        sc.close();
    }
}
