package aadharcard;

public class permutationAndCombination {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int result=perAndCom(4,2);
		System.out.println(result);
	}
	
	public static int perAndCom(int n, int r) {
		int fac=1,m;
		m=n;
		while(m>0) {
			fac *= m;
			m--;
		}
		int npr=1,min;
		min=n-r;
		while(min>0) {
			npr *= min;
			min--;
		}
		int div;
		div=fac/npr; 
		
		return div;
	}

}
