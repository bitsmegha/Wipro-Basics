   class Demo
{
	
	public int add(int x,int y)
	
	{
	return x+y;
	}
	public int sub(int x,int y)
	{
	return x-y;
	}
	 public String add(String s1,String s2)
	{
	return s1+s2;
	}
}





class DemoController
{
	public static void main(String args[])
	{
		
	Demo ob=new Demo();
	System.out.println(ob.add(3,6));
	System.out.println(ob.sub(4,1));
	String s1="hello";
	String s2="world";
	String s3=ob.add(s1,s2);
	System.out.println(s3);
	}
}