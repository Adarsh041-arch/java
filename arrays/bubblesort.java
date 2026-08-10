package arrays;
import java.util.*;

public class bubblesort {
    public int[] bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
    public int[] bsort(int[] num1){
        for(int k=0;k<num1.length;k++){
            for(int l=0;l<num1.length-1-k;l++){
                if(num1[l]>num1[l+1]){
                    int temp=num1[l];
                    num1[l]=num1[l+1];
                    num1[l+1]=temp;
                }
            }
            
        }
        return num1;


    }

    public static void main(String[] args) {
        bubblesort bs = new bubblesort();
        int arr[] = {1, 3, 8, 5, 6};
        System.out.println(Arrays.toString(bs.bsort(arr)));
    }
    
}
