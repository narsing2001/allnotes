//11)Print elements of two dimensional array.Int [][]x={{10,20,30},{40,50,60}};Using normal for loop
public class prog9 {
    public static void main(String[] args) {
        int [][]arr={{10,20,30},{40,50,60}};

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++)
            System.out.println("array"+i+"-"+j+"th"+"index element is:"+arr[i][j]);
        }
//jagged array example with pattern
    }
}
/*output:--------------------------------------
array0-0thindex element is:10
array0-1thindex element is:20
array0-2thindex element is:30
array1-0thindex element is:40
array1-1thindex element is:50
array1-2thindex element is:60
 */