 import java.util.Scanner;
import java.util.Arrays;
class BinarySearch
{	
	public static void main(String args[])
	{
	Scanner s=new Scanner(System.in);
	int Arrays[]={23,43,47,56,67,76,54,32,98,190,9};
	int key=s.nextInt();
	int pos=Arrays.BinarySearch(Arrays,key);
	if(pos!=-1)
	{
		System.out.println("key found at "+pos);
	}
		else{
			System.out.println("not found");
}
}
}
