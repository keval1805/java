package aadharcard;

public class pattern14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j,k,n=4;
		for(i=n;i>=1;i--) {
			for(k=4;k>=i;k--) {
				System.out.print(" ");
			}
			for(j=i*2-1;j>=1;j--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
