package arrays;

public class flight {
    //sort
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

    //search
    public int binsear(int[] num1,int target){
        int left=0;
        int right=num1.length-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(num1[mid]==target){
                return mid;
            }
            else if(num1[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return -1;
    }

}
