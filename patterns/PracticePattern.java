package patterns;

public class PracticePattern {
    public static void main(String[] args) {
//1.Solid Rectangle 4 rows 5 columns       
        // for(int i=0;i<4;i++){
        //     for(int j=0;j<=4;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

//2.Hollow rectangle
        // int n=4;
        // int m=5;
        // int i,j=1;
        // for(i=1;i<=n;i++){
        //     for(j=1;j<=m;j++){
        //         if(i==1 || j==1 || i==n || j==m){
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }
         //Floyds triangle
        //  int sum =0;
        //  for(int i=1;i<=5;i++){
        //     for(int j=0;j<i;j++){
        //         sum=sum+1;
        //         System.out.print(sum);
        //         System.out.print("  ");
        //     }
        //     System.out.println();
        //  }
        // 0,1 triangle
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1");
                    System.out.print(" ");
                }
                else{
                    System.out.print("0");
                    System.out.print(" ");
                }

            }
            System.out.println();

        }
    }
    
}
