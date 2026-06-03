package aadharcard;
import java.util.HashMap;
public class arrayMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,Integer> hashMap=new HashMap<>();
		hashMap.put (null,null);
		hashMap.put(10,25);
		hashMap.put(25,33);
		System.out.println(hashMap.isEmpty());
		System.out.println(hashMap.containsValue(25));
		System.out.println(hashMap);
	}

}
