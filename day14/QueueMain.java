package day14;

public class QueueMain {

	public static void main(String[] args) {
		MyQueue mq=new MyQueue();
		INode<Integer> n1=new MyNode<Integer>(56);
		INode<Integer> n2=new MyNode<Integer>(30);
		INode<Integer> n3=new MyNode<Integer>(70);
		mq.enqueue(n1);
		mq.enqueue(n2);
		mq.enqueue(n3);
		mq.print();
		System.out.println();
		mq.dequeue();
		mq.print();
		System.out.println();
		

	}

}
