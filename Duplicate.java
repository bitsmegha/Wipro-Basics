import java.util.Scanner;
import java.util.Random;
class Duplicate{
	public static void main(String args[]){
Scanner sc = new Scanner(System.in);

Random r=new Random();
		int[] ar=new int[9];
		for(int i=0;i<9;i++){
			int num;
			boolean duplicate;
			do{
			num=Math.abs(r.nextInt()%99)+10;
			duplicate=false;
			for(int j=0;j<i;j++){
				if(ar[j]==num){
					duplicate=true;	
					break;
				}
			}
			}while(duplicate);
			ar[i]=num;
		}
		for(int i=0;i<9;i++){
			System.out.print(ar[i]+" ");
		}


		System.out.println();
		System.out.println("---------------");




//print even nos in array
		System.out.print("enter size: ");
		int sizes=sc.nextInt();
		int[] A=new int[sizes];
		int count=0;
		while(count<sizes){
			int nums=Math.abs(r.nextInt()%99)+10;
			if(nums%2==0){
				boolean duplicates=false;
				for(int i=0;i<count;i++){
					if(A[i]==nums){
						duplicates=true;
						break;	
					}
				}
				if(!duplicates){
					A[count++]=nums;
				}
			}
		}
		for(int i=0;i<sizes;i++){
			System.out.print(A[i]+" ");
		}


		System.out.println();
}
}
