package aadharcard;

public class pattern4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j;
		for(i=1;i<=5;i++) {
			for(j=1;j<=5;j++) {
				if(i>1 && i<5 && j>1 && j<5) {
						System.out.print(" ");
						continue;
				}
				
				System.out.print("*");
				
			}
			System.out.println();
		}
	}

}
