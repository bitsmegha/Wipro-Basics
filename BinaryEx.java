import java.util.Scanner;
import java.util.Arrays;
class BinaryEx
{	
	public static void main(String args[])
	{
	Scanner s=new Scanner(System.in);
	int A[]={23,43,47,56,67,76,54,32,98,190,9};
	int key=s.nextInt();
	int pos=Arrays.binarySearch(A,key);
	if(pos!=1){
		System.out.println("Key found at"+pos);
		}
	else{
		System.out.println("not found");
	}
	Arrays.sort(A);
	for(int n:A){
		System.out.println(n);
			}
}
}

