package day14;
/*
 * Ability to delete the first
element in the LinkedList
of sequence 56->30->70 - Write pop method
- Note there is new head
- Final Sequence: 30->70
 * 
 * 
 * */

public class UC5 {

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
			ml.pop();
			ml.traverse();

		}
}
