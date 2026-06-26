package day14;
/*Ability to delete 40 from the Linked
List sequence of 56->30->40->70
and show the size of LinkedList is 3
- Write Junit Test Case as demonstrated in class
- Search LinkedList to find node with key value 40
- Delete the node
- Implement size() and show the Linked List size is 3
- Final Sequence: 56->30->70
 * */
public class UC9 {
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
		System.out.println();
		ml.remove(40);
		ml.traverse();
		System.out.println();
		System.out.println(ml.size());
		
		
	}

}
