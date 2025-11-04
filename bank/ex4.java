//pass negative number as the array size
class ex4{
public static void main(String []args){
try{
int arr[]=new int[-5];
} catch(NegativeArraySizeException e){
System.out.println("cannot create array with negative size:"+e);
}
}
}

/*output:
C:\Users\Narsing Patil\OneDrive\Desktop\tdit_practise>java ex4
cannot create array with negative size:java.lang.NegativeArraySizeException: -5
*/
