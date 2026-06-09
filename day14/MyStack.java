package day14;

public class MyStack {
	MyLinkedList ml;

	public MyStack() {
		ml=new MyLinkedList();
	}
	public void push(INode node) {
		ml.add(node);
	}
	public void pop() {
		ml.pop();
	}
	public Object peek() {
		return ml.head.getKey();
	}
	public boolean isEmpty() {
		if(ml.head!=null) {
			return false;
		}
		return true;
	}
	public void print() {
		ml.traverse();
	}

}
