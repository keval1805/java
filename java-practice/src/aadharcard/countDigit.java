package aadharcard;

public class countDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int result=countDig(3456);
		System.out.println(result);
	}
	public static int countDig(int a) {
		int count=0;
		while(a>0) {
			
			a=a/10;
			count++;
		}
		return count;
	}

}
