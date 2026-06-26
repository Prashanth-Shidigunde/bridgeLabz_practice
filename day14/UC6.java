package day14;
/*
 Ability to delete the last
element in the LinkedList
of sequence 56->30->70 - Write popLast method
- Note there is new tail
- Final Sequence: 56->30
 * */

public class UC6 {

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
			ml.popLast();
			ml.traverse();

		}
}
