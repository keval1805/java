package aadharcard;
import java.util.Scanner;
public class tablrOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Number: ");
		int Number=sc.nextInt();
		int Result;
		for(int i=1;i<=10;i++) {
			Result=Number*i;
			System.out.println(Number + "*" +i + "=" + Result);
		}
		
	}

}
