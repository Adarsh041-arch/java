package arrays;

public class quest {
    // sort
    //search salary 50000
    public int salary(int[] num1,int target){
        for(int k=0;k<num1.length-1;k++){
            for(int l=0;l<num1.length-1-k;l++){
                if(num1[l]>num1[l+1]){
                    int temp=num1[l];
                    num1[l]=num1[l+1];
                    num1[l+1]=temp;
                }
            }
            
        }
        //binary search 50000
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
    public int booksearch(int[] num1,int id){
        //sort
        for(int k=0;k<num1.length-1;k++){
            for(int l=0;l<num1.length-1-k;l++){
                if(num1[l]>num1[l+1]){
                    int temp=num1[l];
                    num1[l]=num1[l+1];
                    num1[l+1]=temp;
                }
            }
            
        }
        //search
        int left=0;
        int right=num1.length-1;
        int comparisions=0;
        while(left<=right){
            int mid=(left+right)/2;
            if(num1[mid]==id){
                comparisions++;
                return comparisions;
                
            }
            else if(num1[mid]<id){
                left=mid+1;
                comparisions++;
            }
            else{
                right=mid-1;
                comparisions++;
            }
        }
        return -1;


    }



    public static void main(String[] args){
        int[] salary={2001,3000,5008,1000,4000,5111};
        quest q1=new quest();
        
        System.out.println(q1.booksearch(salary,5008));
    }
}
