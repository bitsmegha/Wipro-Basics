class Pattern{
	public static void main(String[] args){
		for(int i=1;i<=5;i++){
			for(int j=1;j<=5;j++){
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("-------------");

//print same nos in one line as 11111
		for(int i=1;i<=5;i++){
			for(int j=1;j<=5;j++){
				System.out.print(i+" ");
			}
			System.out.println();
		}

		System.out.println("-------------");

//print nos as 1 22 333....
		for(int i=1;i<=5;i++){
			for(int j=1;j<=i;j++){
				System.out.print(i+" ");
			}
			System.out.println();
		}

		System.out.println("-------------");


//print nos as 11111 2222.....
		for(int i=1;i<=5;i++){
			for(int j=5;j>=i;j--){
				System.out.print(i+" ");
			}
			System.out.println();
		}


		System.out.println("-------------");
//print nos as 1 23 456 78910.......
		int num=1;
		for(int i=1;i<=5;i++){
			for(int j=1;j<=i;j++){
				System.out.print(num+" ");
				num++;
			}
			System.out.println();
		}



		System.out.println("-------------");
//print nos as ***  * *   * *.....
		for(int i=1;i<=5;i++){
			for(int j=1;j<=5;j++){
				if(i==1||i==5||j==1||j==5){
				        System.out.print("*");
			        }
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}

		System.out.println("-------------");

//print nos as **  *  ** * ***.....
		for(int i=1;i<=5;i++){
			for(int j=1;j<=5;j++){
				if(i==1||i==3||i==5||j==1){
				        System.out.print("*");
			        }
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}



	}
} 