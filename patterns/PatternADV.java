package patterns;

public class PatternADV {
    public static void main(String[] args) {
        // Butterfly pattern
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             for(int j=1;j<=(4-i)*2;j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");}
// System.out.println();
//         }
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=(4-i+1);j++){
//                 System.out.print("*");
//             }
//             for(int j=1;j<=(i-1)*2;j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=4-i+1;j++){
//                 System.out.print("*");}
// System.out.println();
//         }

// rhombus
// for(int i=1;i<=5;i++){
//     for(int j=1;j<=5-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=5;j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }

// number pyramid

// for(int i=5;i>=1;i--){
//     for(int j=1;j<=i-1;j++){
//         System.out.print(" ");}
//     for(int j=1;j<=5-i+1;j++){
//         System.out.print(5-i+1);
//         System.out.print(" ");
//     }
//     System.out.println();
// }

//palindrome pyramid
// for(int i=1;i<=5;i++){
//     for(int j=1;j<=5-i;j++){
//         System.out.print(" ");
//     }
//     for(int j=i;j>=1;j--){
//         System.out.print(j);
//     }
//     for(int j=2;j<=i;j++){
//         System.out.print(j);
//     }
//     System.out.println();
// }

//Diamond Pattern

for(int i=1;i<=4;i++){
    for(int j=1;j<=4-i;j++){
        System.out.print(" ");
    }
    for(int j=1;j<=i;j++){
        System.out.print("*");}

    for(int j=1;j<=i-1;j++){
        System.out.print("*");
    }
    System.out.println();
}
for(int i=4;i>=1;i--){
    for(int j=1;j<=4-i;j++){
        System.out.print(" ");
    }
    for(int j=1;j<=i;j++){
        System.out.print("*");}

    for(int j=1;j<=i-1;j++){
        System.out.print("*");
    }
    System.out.println();
}


// Learning: ki jab hume pattern upside down replicate karna ho toh hum bahar wale loop ke (start,stop) ko interchange karte hai and increment hai toh decrement and sign change greater thasn to lower than. 
    }
    
}
