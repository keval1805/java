package aadharcard;
import java.util.Scanner;

public class evenAndOddSumArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		int i;
		
		for(i=0;i<arr.length;i++) {
			System.out.println("Index of an array: " + i);
			arr[i]=sc.nextInt();
		}
		int evensum=0,oddsum=0;
		
		for(i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				evensum+=arr[i];
			}else {
				oddsum+=arr[i];
			}
		}
		System.out.println("Sum of even element is : "+ evensum);
		
		System.out.println("Sum of odd element is : "+ oddsum);
	}
}
