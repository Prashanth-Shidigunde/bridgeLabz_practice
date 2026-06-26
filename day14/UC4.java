package day14;

/*Ability to insert
30 between 56 and 70

- Final Sequence: 56->30->70
 * 
 * */

public class UC4 {

	public static void main(String[] args) {
		INode<Integer> n1=new MyNode<Integer>(56);
		INode<Integer> n2=new MyNode<Integer>(30);
		INode<Integer> n3=new MyNode<Integer>(70);
		MyLinkedList ml=new MyLinkedList();
		ml.append(n1);
		ml.append(n3);
		ml.traverse();
		System.out.println();
		ml.insert(1,n2);
		ml.traverse();

	}

}
