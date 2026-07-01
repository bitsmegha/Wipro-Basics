import java.util.Random;
class Odd
{
	public static void main(String args[])
	{

	Random r=new Random();
	int n=Math.abs(r.nextInt()%90)+10;
	int i=1;
	while(n>0)
	{
	System.out.println(i+" ");
	i+=2;	
	n--;
}
}
}