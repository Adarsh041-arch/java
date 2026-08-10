package math;

import java.util.*;
public class ReverseANumber {

    public static int IntRev(int num){
        int rev=0;
        while(num>0){
            int last_digit=num%10;
            rev=rev*10+last_digit;
            num=num/10;
        }
        return rev;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int reverse=IntRev(num);
        System.out.print(reverse);
}
}
