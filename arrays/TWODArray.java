package arrays;

import java.util.*;
public class TWODArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int number[][]=new int[2][2];

        // for(int i=0;i<2;i++){
        //     for(int j=0;j<2;j++){
        //         number[i][j]=sc.nextInt();
        //     }
        // }

        // for(int i=0;i<2;i++){
        //     for(int j=0;j<2;j++){
        //         System.out.print(number[i][j]+" ");
        //     }
        //     System.out.println();
        // }
       
        
        // Practice
//             System.out.println("Enter a 3x3 matrix:");
// int matrix[][]=new int[3][3];
//         for(int i=0;i<3;i++){
//             for(int j=0;j<3;j++){
//                 matrix[i][j]=sc.nextInt();
                
//             }
//         }
//         System.out.println("Enter the number u want to search:");
//         int x=sc.nextInt();
//         for(int i=0;i<3;i++){
//             for(int j=0;j<3;j++){
//                if(matrix[i][j]==x){
//                 System.out.println("Your number is at "+i+","+j);
//                } 
                
//             }
            

//         }

// 2.Transpose of a matrix
System.out.println("Enter a 3x3 matrix:");
int matrix[][]=new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                matrix[i][j]=sc.nextInt();
                           }
        }
        // print
        for(int j=0;j<3;j++){
            for(int i=0;i<3;i++){
                System.out.print(matrix[i][j]);
          
            }
            System.out.println(" ");
            

        }



    }
    
}
