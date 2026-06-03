package aadharcard;
import java.util.Scanner;
public class fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		System.out.print("0 ");
		System.out.print("1 ");
		
		int x=0,y=1,Result;
		
		for(int i=1;i<n-1;i++) {
			Result=x+y;
			x=y;
			y=Result;
			System.out.print(Result+" ");
		}
		sc.close();
	}

}
