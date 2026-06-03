package aadharcard;
import java.util.Scanner;
public class reverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int arr[]=new int[5];
		System.out.print("Enter the element in array : ");
		for(int i=0;i<arr.length;i++) {
			
			arr[i]=sc.nextInt();
		}
		int arr1[]=new int[arr.length];
		int j=0;
		for(int i=arr.length-1;i>=0;i--) {
			arr1[j]=arr[i];
			j++;
		}
		System.out.println("here is the reverse array : ");
		for(j=0;j<arr1.length;j++) {
			System.out.print(arr1[j]);
		}
	}

}
