package arrays;

import java.util.Arrays;

public class selectionsort {
    public int[] selectsort(int[] arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int smallest=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[smallest]){
                    smallest=j;
                }
            }
            //swap
            int temp=arr[smallest];
            arr[smallest]=arr[i];
            arr[i]=temp;
        }
        return arr;
    }
    public static void main(String[] args){
        selectionsort ss=new selectionsort();
        int[] arr={2,5,1,3,7};
        System.out.println(Arrays.toString(ss.selectsort(arr)));
    }
    
}
