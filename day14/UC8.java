package day14;
/*
 * Ability to insert 40 after 30 to
the Linked List sequence of
56->30->70
- Write Junit Test Case as demonstrated
in class
- Search LinkedList to get Node with key
value 30
- Then Insert 40 to 30
- Final Sequence: 56->30->40->70
 * 
 * 
 * */

public class UC8 {
	public static void main(String[] args) {
		INode<Integer> n1=new MyNode<Integer>(56);
		INode<Integer> n2=new MyNode<Integer>(30);
		INode<Integer> n3=new MyNode<Integer>(70);
		INode<Integer> n4=new MyNode<Integer>(40);
		MyLinkedList ml=new MyLinkedList();
		ml.append(n1);
		ml.append(n2);
		ml.append(n3);
		ml.traverse();
		System.out.println();
		ml.insertAfterElement(30, n4);
		ml.traverse();
		
	}

}
