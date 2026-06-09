package day14;

public class MyQueue {
	MyLinkedList ml;
	public MyQueue() {
		this.ml=new MyLinkedList();
	}
	public void enqueue(INode node) {
		ml.add(node);
	}
	public void dequeue() {
		ml.popLast();
	}
	public boolean isEmpty() {
		if(ml.head!=null) {
			return false;
		}
		return true;
	}
	public int size() {
		return ml.size();
	}
	public void print() {
		ml.traverse();
	}

}
