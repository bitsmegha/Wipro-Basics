import java.util.Random;
class Random1{
	public static void main(String args[]){
	
	Random r=new Random();
	int n1=r.nextInt();
	System.out.println(n1); //both +ve and -ve


	int a=Math.abs(r.nextInt()%9)+1;
	int b=Math.abs(r.nextInt()%90)+10;

	int otp=Math.abs(r.nextInt()+900000)+100000;
	System.out.println(a);

}

}