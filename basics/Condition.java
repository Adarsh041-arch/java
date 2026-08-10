package basics;

import java.util.*;
public class Condition {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age:");
        int age1=sc.nextInt();
        int age2=sc.nextInt();
        if(age1>=18){
            System.out.println("You are an adult");
        }
        else{
            System.out.println("You are not an adult");
        }

        if(age1==age2){
            System.out.println("Equal");
        }
        else if(age1>age2){
            System.out.println("Age1 is greater");
        }
        else{
            System.out.println("Age1 is smaller");
        }

    }
    
}
