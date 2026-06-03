package aadharcard;

import java.util.Arrays;

public class largest8thOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int k=8;
		int arr[]= {10,3,5,2,4,6,1,8,9};
		Arrays.sort(arr);
		int eighthLargest = arr[arr.length - k];
		System.out.println
		(eighthLargest);
		
	}

}
