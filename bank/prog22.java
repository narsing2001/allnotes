/*
write a jabva programme to print the following pattern
---------------------------------------------------------
                      *
                     ***
                    *****
                   *******
                  *********
                 ***********
                *************
                 ***********
                  *********
                   *******
                    *****
                     ***
                      *
---------------------------------------------------

 */
public class prog22 {
    public static void main(String[] args) {
        int n=7;
        int i,j;
        //for the upper diamond pattern
     for( i=1;i<=n;i++){
         //print white spaces according outer for
         for(j=1;j<=n-i;j++){
             System.out.print(" ");
         }
         //print stars after the white spaces condition
         for(j=1;j<=2*i-1;j++){
             System.out.print("*");
         }
         System.out.println();
     }

     //reverse the outer for reverse the condition
        for(i=n-1;i>0;i--){
           //print white spaces according outer for
            for(j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //print stars after the white spaces condition
             for(j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
