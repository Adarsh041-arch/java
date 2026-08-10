package strings;

import java.util.*;
public class Strings {
    // Strings are immutable in java
    public static void main(String[] args) {
        // input
        Scanner sc=new Scanner(System.in);
        // // takes only first token as input
        // String name=sc.next();
        // String surname=sc.next();
        // // concatenate two strings
        // String fullname=name+" "+surname;
        // System.out.println(fullname);
        // // length of string
        // System.out.println(fullname.length());
        // // char at
        // System.out.println(fullname.charAt(4));
        // // compare to
        // System.out.println(name.compareTo(surname));
        // // substring
        // String intro="My name is Adarsh";
        // System.out.println(intro.substring(11));
        // int num=123;
        // System.out.println(Integer.toString(num));
        // String x="1234";
        // System.out.println(Integer.parseInt(x)+1);

        // practice
        // int size=sc.nextInt();
        // int sum=0;
        // String intro[]=new String[size];
        // for(int i=0;i<size;i++){
        //     intro[i]=sc.next();
        //     sum=sum+intro[i].length();
        // }
        // System.out.println(sum);
        // System.out.println("size:"+size);

        // practice 2
        // String test=sc.next();
        // String result=test.replace("e", "i");
        // System.out.println(result);

        // practice 3

        String test=sc.nextLine();
        String username="";
        for(int i=0;i<test.length();i++){
            if(test.charAt(i)=='@'){
                break;
            }
            else{
                username+=test.charAt(i);
            }

        }
        System.out.println("username is:"+username);
    }
    
}
