import java.util.Scanner;
class ArmStrong{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);   
     
  
int n5=sc.nextInt();
		int sum=0,temp1=n5;
		while(n5!=0){
			int rem2=n5%10;
			sum+=rem2*rem2*rem2;
			n5/=10;
		}
		if(sum==temp1){
			System.out.println("Armstrong");
		}
		else{
			System.out.println("not Armstrong");
		}

	}
}