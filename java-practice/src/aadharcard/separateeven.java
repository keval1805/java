package aadharcard;
import java.util.Scanner;
public class separateeven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		for(int i=0;i<arr.length;i++) {
			System.out.println("Enter element in given array : ");
			arr[i]=sc.nextInt();
		}
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				count++;
			}
		}
		int arr1[]=new int[count];
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				arr1[j]=arr[i];
				j++;
			}
		}
		for(int i=0;i<arr1.length;i++) {
			System.out.println("Here is a even number array: " + arr1[i]);
		}
	}

}
