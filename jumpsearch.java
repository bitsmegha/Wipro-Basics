class jumpsearch{
	public static void main(String args[]){
		int[] A={10,20,30,40,50,60};
		int keys=50;
		int jump=(int)Math.sqrt(A.length);
		jump++;
		if(keys==A[jump-1]){
			System.out.println("Found at index "+(jump-1));
		}
		else if(keys > A[jump-1]){
			for(int i=jump;i<A.length;i++){
				if(A[i]==keys){
					System.out.println("found at index "+i);
					break;
				}
			}
		}
		else{
			for(int i=0;i<jump-1;i++){
				if(A[i]==keys){
					System.out.println("found at index "+i);
					break;
				}
		}	}
		}
}