/* demo on command-line argument */
class DemoCommandLine2
{
	public static void main(String ar[])
	{
	int number=Integer.parseInt(ar[0]);
	//System.out.println (number);
	//System.out.println(Integer.toBinaryString(number));
	String s=String.format("%8s",Integer.toBinaryString(number)).replace(' ','0');
	System.out.println(s);	
}
} 