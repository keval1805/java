package aadharcard;

public class sumOfnTerm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=sumOf(25);
		System.out.println(x);
	}
	public static int sumOf(int a ) {
		int sum=0,n=1;
		while(n<=a) {
			sum+=n;
			n++;
		}
		return sum;
	}


}
