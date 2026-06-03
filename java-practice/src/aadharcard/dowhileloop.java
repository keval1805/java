package aadharcard;
import java.util.Scanner;
public class dowhileloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a = sc.nextInt();
		int sum=0,n=0;
		do {
			if(a==0) {
				break;
			}else if(a<0) {
				continue;
			}
			else {
				sum+=n;
				
			}
			
			n++;
		}while(n==a);
		System.out.println(sum);
		sc.close();
	}
	

}
