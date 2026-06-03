package aadharcard;

public class pattern3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j,k,l;
		for(i=1;i<=7;i++) {
			if(i<5) {
				for(j=1;j<=i;j++) {
					System.out.print("*");
				}
				System.out.println();
			}
		}
		for(k=3;k>=1;k--) {
			for(l=1;l<=k;l++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	

}
