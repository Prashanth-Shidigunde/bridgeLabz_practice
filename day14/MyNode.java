package day14;

public class MyNode<K extends Comparable<K>> implements INode<K>,Comparable<MyNode<K>>{
	 K key;
	INode next;
	public MyNode(K key) {
		super();
		this.key = key;
	}
	public K getKey() {
		return key;
	}
	public INode getNext() {
		return next;
	}
	public void setNext(INode next) {
		this.next = next;
	}
	@Override
	public void setKey(K key) {
		this.key=key;
	}
	@Override
	public int compareTo(MyNode<K> other) {
		return this.key.compareTo(other.key);
	}

}
