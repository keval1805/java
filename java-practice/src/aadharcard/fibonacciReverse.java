package aadharcard;
import java.util.Scanner;
public class fibonacciReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		
		if(n==0) {
			System.out.println("1");
		}
		if(n==1) {
			System.out.println("2");
		}
		int i=1,Result=0,x=0,y=1;
		
		while(Result<n) {
			Result=x+y;
			x=y;
			y=Result;
			i++;
		
			if(Result>n) {
				System.out.println(i);
				break;
			}
		}
	}

}