package day14;

public class Main {

	public static void main(String[] args) {
		MyNode<Integer> node1=new MyNode<Integer>(10);
		MyNode<Integer> node2=new MyNode<Integer>(20);
		MyNode<Integer> node3=new MyNode<Integer>(30);
		MyNode<Integer> node4=new MyNode<Integer>(40);
		MyNode<Integer> node5=new MyNode<Integer>(50);
		MyNode<Integer> node6=new MyNode<Integer>(60);
		MyLinkedList ll=new MyLinkedList();
		ll.add(node1);
		ll.add(node2);
		ll.add(node3);
		ll.add(node4);
		ll.add(node5);
		ll.traverse();
		System.out.println();
		System.out.println(ll.size());
		System.out.println();
		System.out.println(ll.search(30));
		ll.remove(10);
		ll.traverse();
		System.out.println();
		ll.remove(20);
		ll.traverse();
		System.out.println();
		System.out.println(ll.isEmpty());
		ll.append(node2);
		System.out.println(ll.index(20));
		ll.insert(2,node1);
		ll.insert(4, node6);
		ll.traverse();
		System.out.println();
		System.out.println(ll.pop());
		ll.traverse();
		
		
		

	}

}

//		INode temp=node1;
//		while(temp!=null) {
//			System.out.print(temp.getKey());
//			if(temp.getNext()!=null) {
//				System.out.print(" --> ");
//			}
//			temp=temp.getNext();
//		}