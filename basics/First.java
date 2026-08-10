package basics;

import java.util.*;
class First{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name:");
        String name=sc.next();// only takes first word
        // nextline() takes whole line as input
        //nextInt() takes int as input
        //nextFloat() takes float as input
        System.out.println(name);
    }
}