import java.util.Random;
class OneD{
	public static void main(String args[]){
	int A[]=new int[9];
	
	
	OneD r=new OneD();
	int count=0;
	while(count<9){
	int num=Math.abs(r.nextInt(9))+1;
	boolean found=false;
	for(int i=0;i<count;i++){
	if(A[i]==num){
	found=true;
	break;
	}

}
	if(!found){
	A[count] =num;
	count++;
	}
	}
