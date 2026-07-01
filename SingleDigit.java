 /*import java.util.Scanner;
 class SingleDigit
{
	public static void main(String args[])
	
	{
	Scanner sc=new Scanner(System.in);
	int s=sc.nextInt();
	int n=123;
	 int sum=0;
	for(i=1;i<=n;i++)
{

	while(n>0)
	{
		s=n+i;
	}
	
	System.out.println(s);
}
	System.out.println(sum);

}
}*/





import java.util.Scanner;
class SingleDigit{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
	if(n>1 && n<9)
	{
		System.out.println(n);
	}
	else if(n%9==0)
	{
		System.out.println("9");
	}
	else{
		System.out.println(n%9);
	}
}	
}
	