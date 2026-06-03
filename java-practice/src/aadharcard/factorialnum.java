package aadharcard;
import java.util.Scanner;
public class factorialnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		int sum=0;
		
		while(a==0) {
			int b=a-1;
			a=a*b;
			sum+=a;
			a--;
		}
		System.out.println(sum);
		sc.close();
	}

}
