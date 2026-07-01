/* demo on command-line argument */
class DemoCommandLine
{
	public static void main(String ar[])
	{
	String name=ar[0];
	double cgpa=Double.parseDouble(ar[1]);
	System.out.println("hey "+name);
	System.out.println("cgpa= "+cgpa);
	}
} 