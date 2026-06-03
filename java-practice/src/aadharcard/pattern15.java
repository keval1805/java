package aadharcard;

public class pattern15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j,k,n=4,space=n,star=0;
		for(i=1;i<=n*2;i++) {
			if(i<=n) {
				star++;
				space--;
			}else {
				space++;
				star--;
			}
			for(k=1;k<=space;k++) {
				System.out.print(" ");
			}
			for(j=1;j<=star;j++) {
				System.out.print("* ");
			}
			System.out.println();
			
		}
	}

}
