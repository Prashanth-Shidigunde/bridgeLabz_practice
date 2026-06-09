package day14;
/*
 * Ability to search
LinkedList to find Node
with value 30

- Write Junit Test Case as
demonstrated in class
- Loop through LinkedList to
find node with key 30*/

public class UC7 {

	public static void main(String[] args) {
		INode<Integer> n1=new MyNode<Integer>(56);
		INode<Integer> n2=new MyNode<Integer>(30);
		INode<Integer> n3=new MyNode<Integer>(70);
		MyLinkedList ml=new MyLinkedList();
		ml.append(n1);
		ml.append(n2);
		ml.append(n3);
		ml.traverse();
		System.out.println();
		System.out.println(ml.search(30));
	}
}
