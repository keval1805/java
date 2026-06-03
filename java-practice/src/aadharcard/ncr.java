package aadharcard;

public class ncr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x= ncrFormula(5,0);
		System.out.println(x);
	}
	
	public static int ncrFormula(int a,int b) {
		int nfact=1,rfact=1,minfact=1,result,p=a-b;;
		while(a>0) {
			nfact*=a;
			a--;
		}
		while(b>0) {
			rfact*=b;
			b--;
		}
		
		while(p>0) {
			minfact*=p;
			p--;
		}
		
		result = nfact / (rfact*minfact);
		return result;
	}

}
