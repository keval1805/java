package aadharcard;
import java.util.Scanner;
public class areaOfCircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final double pi=3.14;
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		double area,perameter;
		area=pi*r*r;
		perameter=2*pi*r;
		System.out.println(area);
		System.out.println(perameter);
	}

}
