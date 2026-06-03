package aadharcard;

public class pattern12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j,k,m,y,n=3,star=0,x=n;
		for(i=1;i<=2*n-1;i++) {
			if(i<=n) {
				star++;
				x--;
			}
			else {
				star--;
				x++;
			}
			for(k=1;k<=x;k++) {
				System.out.print(" ");
			}
			
			for(j=1;j<=star;j++) {
				System.out.print("*");
			}
			for(m=1;m<=n-1;m++) {
				for(y=1;y<=n-1;y++) {
					if(i==1 || i==n*2-1) {
						continue;
					}
					System.out.print("*");
				}
			}
			System.out.println();
		}
		
	}

}
