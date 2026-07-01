class Addition
{
	
	int add(int x,int y)
	
	{
	return x+y;
	}
	}




class AddController
{
	public static void main(String ar[])
	{
	int a=Integer.parseInt(ar[0]);
	int b=Integer.parseInt(ar[1]);


	Addition ob=new Addition();
	 int c=ob.add(a,b);
	System.out.println(c);
	}
}


