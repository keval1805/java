package aadharcard;
import java.util.Scanner;
public class arrayBasic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]=new int[10];
		Scanner sc = new Scanner(System.in);
		for(int i=0;i<arr.length;i++) {
			System.out.println("Enter the index for array: " + i);
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(" " + i + "=" + arr[i]);
		}
	}

}
