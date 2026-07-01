class Reverse
{
	public int rev(int n){
	int reverse=0;
	while(n!=0)
	{
	int digit=n%10;
	reverse=reverse*10+digit;
	n=n/10;
	}
	return reverse;
	}
}





//import java.util.Random;
class ReverseController
{	
	public static void main(String ar[])
	{
	int n=Integer.parseInt(ar[0]);
	Reverse ob=new Reverse();
	int result=ob.rev(n);
	System.out.println("reverse number "+result);
	}
		
}