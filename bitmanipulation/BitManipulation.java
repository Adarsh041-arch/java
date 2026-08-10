package bitmanipulation;

import java.util.Scanner;

public class BitManipulation {
    public static void main(String[] args) {
        // Get bit
        // int n=5;//0101
        // int pos=3;//0
        // int bitmask=1<<pos;

        // if((bitmask & n)==0){
        //     System.out.println("The bit is 0");
        // }
        // else{
        //     System.out.println("The bit is 1");
        // }

        // set bit
        // int n=5;//0101
        // int pos=1;//0
        // int bitmask=1<<pos;
        // int setbit=bitmask | n;
        // System.out.println(setbit);

        // clear bit
        // int n=5;//0101
        // int pos=2;//1
        // int bitmask=1<<pos;
        // int newbitmask= ~bitmask;
        // int output=newbitmask & n;
        // System.out.println(output);//1

        //update bit
        Scanner sc=new Scanner(System.in);
        int operator=sc.nextInt();
        // operator =1 -set  operator =0 -clear
        int n=5;//0101
        int pos=2;
        int bitmask=1<<pos;

        if(operator==1){
            System.out.println(bitmask | n);
        }
        else{
            int newbitmask=~bitmask;
            System.out.println(newbitmask&n);
        }





    }
    
}
