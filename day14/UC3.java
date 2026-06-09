package day14;

/*Ability to create Linked
List by appending 30 and
70 to 56
- Node with data 56 is First Created
- Next Append 30 to 56
- Finally Append 70 to 30
- LinkedList Sequence: 56->30->70
 * 
 * */

public class UC3 {

	public static void main(String[] args) {
		INode<Integer> n1=new MyNode<Integer>(56);
		INode<Integer> n2=new MyNode<Integer>(30);
		INode<Integer> n3=new MyNode<Integer>(70);
		MyLinkedList ml=new MyLinkedList();
		ml.append(n1);
		ml.append(n2);
		ml.append(n3);
		ml.traverse();

	}

}
