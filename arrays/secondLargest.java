package arrays;

public class secondLargest {
    public static int secLar(int[] num1){
        int largest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for(int i=0;i<num1.length;i++){
            if(num1[i]>largest){
                secondLargest=largest;
                largest=num1[i];
            }
            else if(num1[i]>secondLargest && num1[i] != largest){
                secondLargest=num1[i];
            }
        }
        return secondLargest;
    }
    public static void main(String[] args){
        int[] arr={1,2,4,6,7,8,0,9};
        System.out.println(secLar(arr));
    }

    }
    

