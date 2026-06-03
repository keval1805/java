package aadharcard;
import java.util.Scanner;
public class primeInRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt(),n=sc.nextInt();
		int i,j,k=0;
		i=m;
		for(i=m;i<=n;i++) {
			k=0;
			for(j=2;j<i;j++) {
				if(i%j==0) {
					k++;
					break;
				}
				
			}
			if(k==0) {
				System.out.println(i);
			}
		}
	
	}

}
