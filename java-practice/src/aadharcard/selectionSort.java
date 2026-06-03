package aadharcard;
import java.util.Scanner;
public class selectionSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,j,n;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Size of an Array: ");
		n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter Element in Array: ");
		for(i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		for(i=0;i<n-1;i++) {
			int min=i;
			for(j=i+1;j<n;j++) {
				if(arr[j]<arr[min]) {
					min=j;
				}
			}
			int temp=arr[min];
			arr[min]=arr[i];
			arr[i]=temp;
		}
		
		for(i=0;i<n;i++) {
			System.out.println("sorted array element: "+ arr[i]);
		}
		
	}

}
