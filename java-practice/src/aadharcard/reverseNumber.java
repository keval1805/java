package aadharcard;
import java.util.Scanner;
public class reverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int rev=0,rem=0,copy=n;
		while(n>0) {
			rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		System.out.println(rev);
		if(rev==copy) {
			System.out.println("it is palindrome");
		}
		else {
			System.out.println("it is not palindrome");
		}
		sc.close();
	}

}
