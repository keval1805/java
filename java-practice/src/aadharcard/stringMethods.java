package aadharcard;

public class stringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s=new String("hello");
		String s1=new String(" World");
		
		
		String s3=s.concat(s1);
		
		System.out.println(s3);
		System.out.println(s3.charAt(5));
		System.out.println(s3.codePointAt(3));
		System.out.println(s3.codePointBefore(5));
		System.out.println(s3.codePointCount(0, 8));
		System.out.println(s3.compareTo(s));
		System.out.println(s3.contentEquals(s1));
		System.out.println(s3.endsWith("d"));
		System.out.println(s3.describeConstable());
		System.out.println(s3.hashCode());
		System.out.println(s3.indent(4));
		System.out.println(s3.indexOf("d", 3));
		System.out.println(s3.indexOf(s1, 0));
		System.out.println(s3.intern());
	}

}
