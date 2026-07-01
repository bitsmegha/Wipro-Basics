import java.util.Scanner;
class Palindrome{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);   
int n2=sc.nextInt();
		int rev1=0,temp=n2;
		while(n2!=0){
			int rem1=n2%10;
			rev1=rev1*10+rem1;
			n2/=10;
		}
		if(temp==rev1){
			System.out.println("palindrome");
		}
		else{
			System.out.println("not palindrome");
		}
}
}
