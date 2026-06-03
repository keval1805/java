package aadharcard;
import java.util.Scanner;
public class evenElementArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		int i;
		
		for(i=0;i<arr.length;i++) {
			System.out.println("Index of an array: " + i);
			arr[i]=sc.nextInt();
		}
		for(i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println(arr[i]);
			}
		}
	}

}
