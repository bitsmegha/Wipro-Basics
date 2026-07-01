import java.util.Scanner;
class Real{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int flag=1;
		if(n<=1){
			flag=0;
		}
		else{
			for(int i=2;i<=n/2;i++){
				if(n%i==0){
					flag=0;
					break;
				}
			}
		}
		if(flag==1){
			System.out.println("prime");
		}
		else{
			System.out.println("not prime");
		}


			System.out.println("-----------");
