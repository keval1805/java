package aadharcard;
import java.util.Scanner;
public class whilel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		int num;
		int sum=0;
		while(true) {
			num=sc.nextInt();
			if(num==0) {
				break;
			}
			if(num >0) {
				sum +=num;
			}
		}
		System.out.println(sum);
		sc.close();
	}

}
