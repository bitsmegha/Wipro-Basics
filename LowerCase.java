class LowerCase
{
	public static void main(String args[]){
	String s1="MEGHANA";
	String s2=s1.toLowerCase();
	System.out.println(s2);
			
	
	String s3="maggie";
	String s4=s3.toUpperCase();
	System.out.println(s4);


	int len=s4.length();
	System.out.println("string length ="+len);
	
	String s5=s1+" "+s2+" "+s3+" "+s4+" "+len;


	System.out.println(s5);
	
	String str="welcome to the java coding class world.java is easy to learn";
	String key="java";
		
	int index=str.indexOf(key);

	System.out.println("found at "+index+"position");

	
	 index=str.lastIndexOf(key);

	System.out.println("found at "+index+"position");


	char c=str.charAt(13);
	

			


	
	

}
}

