public class square_patt {
    public static void main(String[] args) {
        int row=8;
        int col=8;

        int i,j;
        for(i=1;i<=row;i++){
            for(j=1;j<=col;j++){
                if(i==1||i==row||j==1||j==col){
                    System.out.print("*"+" ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
