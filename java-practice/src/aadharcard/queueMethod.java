package aadharcard;
import java.util.PriorityQueue;
import java.util.Queue;
public class queueMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<Integer> queue=new PriorityQueue<>();
		Queue<Integer> queue1=new PriorityQueue<>();
		queue.add(25);
		queue.add(5);
		queue.add(2);
		queue.add(10);
		queue.add(1);
		System.out.println(queue);
		System.out.println(queue.peek());
		System.out.println(queue);
		System.out.println(queue.poll());
		System.out.println(queue);
		System.out.println(queue.isEmpty());
		System.out.println(queue.size());
		System.out.println(queue.contains(null));
		System.out.println(queue.containsAll(queue1));
		System.out.println(queue1);
	}

}
