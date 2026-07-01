import java.util.Random;
import java.util.Scanner;
class Read
{
	public static void main(String args[])
	{
Scanner sc=new Scanner(System.in);
	Random r=new Random();
	int size=Math.abs(r.nextInt()%10)+1;
	
	int[] ar=new int[size];
	for(int i=0;i<size-1;i++)
	{
ar[i]=sc.nextInt();
}
for(int i=0;i<=size-1;i++){
	System.out.println(ar[i]+" ");
	}
	}
}  

