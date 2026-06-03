package aadharcard;
import java.util.Scanner;
public class secondMaxArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		int i;
		for(i=0;i<arr.length;i++) {
			System.out.println("Enter the element at the index : " + i);
			arr[i]=sc.nextInt();
		}
		int secmax = arr[0],max=arr[0];
		for(i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				secmax=max;
				max=arr[i];
			}else if(secmax== max && max>arr[i] ){
				secmax=arr[i];
			}else if(max==arr[i]){
				max=arr[i];
				secmax=arr[i];
			}
		}
		System.out.println("Second Max of an Array is : "+ secmax);
	}

}
