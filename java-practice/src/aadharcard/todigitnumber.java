package aadharcard;
import java.util.Scanner;
public class todigitnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		if(a<0) {
			System.out.println("Number is negative");
		}
		else if(a>=0 && a<10) {
			System.out.println("Number is one digit.");
		}
		else if(a>=10 && a<=99){
			
			System.out.println("Number is in two digit.");
		}
		else {
			System.out.println("Number is Invalid");
		}
		
		sc.close();
	}

}
