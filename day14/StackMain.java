package day14;

public class StackMain {

	public static void main(String[] args) {
		MyStack s1=new MyStack();
		INode<Integer> n1=new MyNode<Integer>(56);
		INode<Integer> n2=new MyNode<Integer>(30);
		INode<Integer> n3=new MyNode<Integer>(70);
		s1.push(n1);
		s1.push(n2);
		s1.push(n3);
		s1.print();
		System.out.println();
		s1.pop();
		//System.out.println();
		System.out.println(s1.peek());
		s1.print();
		System.out.println();
		System.out.println(s1.isEmpty());
	}

}
