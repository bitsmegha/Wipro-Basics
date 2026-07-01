 import java.util.Scanner;
import java.util.Arrays;
class LinearArray
{	
	public static void main(String args[])
	{
	Scanner s=new Scanner(System.in);
	int A[]={23,43,47,56,67,76,54,32,98,190,9};
	int key=s.nextInt();
	boolean flag=false;
		for(int i=0;i<A.length;i++)
		{
			if(A[i]==key)
			{
				flag=true;
				System.out.println("search elment "+key+" found at "+(i+1)+" loc.");
			}
		}
	if(!flag){
		System.out.println("search element not found");
		Arrays.sort(A);
		for(int n:A){
		System.out.println(n);
	}
}
}
}