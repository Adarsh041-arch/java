package arrays;

import java.util.Scanner;
// Arrays are a list of similar element of similar datatype. Elements ka memory address ek dusre ek baju mei hota hai
public class arrayspractice {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int marks[]=new int[3];
        // How to take input in array
        for(int i=0;i<3;i++){
            marks[i]=sc.nextInt();
        }
        // How to print array
        for(int i=0;i<3;i++){
            System.out.println(marks[i]);
        }
        
    }
    
}
