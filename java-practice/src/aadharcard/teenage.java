package aadharcard;
import java.util.Scanner;
public class teenage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age : ");
		a = sc.nextInt();
		
		String result= a>=12 && a<=19 ? "Teenage" : "Not teenage";
		System.out.println(result);
		sc.close();
	}

}
