package aadharcard;

public class pattern13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j,k,n=4;
		
		for(i=1;i<=4;i++) {
			for(k=4;k>=i;k--) {
				System.out.print(" ");
			}
			for(j=1;j<=2*i-1;j++) {
				
				System.out.print("*");
			}
			System.out.println();
			
		}
	}

}
