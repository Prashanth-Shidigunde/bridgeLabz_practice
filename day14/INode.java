package day14;

public interface INode<K extends Comparable<K>> {
	public K getKey();
	public void setKey(K key);
	public void setNext(INode<K> next);
	public INode getNext();
	
}
