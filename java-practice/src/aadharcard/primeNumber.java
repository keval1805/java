package aadharcard;

public class primeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 13,k=0;
		for(int i=2;i<a;i++) {
			if(a%i==0) {
				k++;
			}
		}
		
		int j=k;
		if(j==0) {
			System.out.println("the given number is prime number");
		}
		else {
			System.out.println("the given number is not prime number");
		}
	}

}
