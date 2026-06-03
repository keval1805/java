package aadharcard;
import java.util.Scanner;
public class countPrimeInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[4];
		for(int i=0;i<arr.length;i++) {
			System.out.println("Enter element in Array : ");
			arr[i]=sc.nextInt();
		}
		int k=0,count=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=2;j<arr[i];j++) {
				if(arr[i]%j==0) {
					k++;
				}
			}
			if(k==0) {
				count++;
			}
		}
		System.out.println("Even numbers in an Array is : " + count);
	}

}
