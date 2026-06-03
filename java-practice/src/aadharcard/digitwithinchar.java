package aadharcard;
import java.util.Scanner;
public class digitwithinchar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		char ch = sc.next().charAt(0);
		
		if(ch >= 48 && ch<=  57 ) {
			System.out.println("There is a Digit within char.");
		}
		else {
			System.out.println("There is no any digit.");
		}
		sc.close();
	}

}
