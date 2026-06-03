package aadharcard;

public class pattern5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j,k,n=4,star=0,x=n;
		for(i=1;i<=2*n-1;i++) {
			if(i<=n) {
				star++;
				x--;
			}else {
				star--;
				x++;
			}
			
			for(k=1;k<=x;k++) {
				System.out.print(" ");
			}
		
			for(j=1;j<=star;j++) {
				
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
