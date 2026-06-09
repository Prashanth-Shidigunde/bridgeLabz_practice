package day14;

/*
 * Ability to create Linked
List by adding 30 and 56
to 70
- Node with data 70 is First Created
- Next 30 is added to 70
- Finally 56 is added to 30
- LinkedList Sequence: 56->30->70
 * 
 * 
 * 
 * 
 * */

public class UC2 {

	public static void main(String[] args) {
		INode<Integer> n1=new MyNode<Integer>(56);
		INode<Integer> n2=new MyNode<Integer>(30);
		INode<Integer> n3=new MyNode<Integer>(70);
		MyLinkedList ml=new MyLinkedList();
		ml.add(n3);
		ml.add(n2);
		ml.add(n1);
		ml.traverse();

	}

}
