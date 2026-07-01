import java.util.Scanner;
class PrimeNo{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);   
     
   
int n3=sc.nextInt();
		int n4=sc.nextInt();
		for(int i=n3;i<=n4;i++){
			if(i<=1){
				continue;
			}
			int flag1=1;
			for(int j=2;j<=i/2;j++){
				if(i%j==0){
					flag1=0;
					break;
				}
			}
		if(flag1==1){
			System.out.print(i+" ");
		}
			System.out.println();
		}
}
}

