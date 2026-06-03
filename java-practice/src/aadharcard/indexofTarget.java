package aadharcard;
import java.util.Scanner;
public class indexofTarget {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int arr[]=new int[6];
		for(int i=0;i<arr.length;i++) {
			System.out.println("Enter the value in array : ");
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the index to find element: ");
		int target=sc.nextInt();
		for(int i=0;i<arr.length;i++) {
			if(i==target) {
				System.out.println("Target value is : "+ arr[i]);
			}
			
		}
	}

}
