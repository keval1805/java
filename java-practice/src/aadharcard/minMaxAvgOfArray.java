package aadharcard;
import java.util.Scanner;
public class minMaxAvgOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		int i,sum=0;
		for(i=0;i<arr.length;i++) {
			System.out.println("Enter the element in array at index : " + i);
			arr[i]=sc.nextInt();
			sum+=arr[i];
		}
		int max=arr[0],min=arr[0];
		for(i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<min) {
				min=arr[i];
				
			}
			
			
		}
		double avg=(double)sum/arr.length;
		System.out.println("Max : "+ max);
		System.out.println("Min : " + min);
		System.out.println("AVG : "+ avg);
	}

}
