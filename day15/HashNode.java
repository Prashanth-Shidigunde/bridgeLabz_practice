package day15;

public class HashNode<K,V> {
	
	public K key;
	private V value;
	HashNode next;
	
	public HashNode(K key,V value) {
		this.key=key;
		this.value=value;
		
	}
	public K getKey() {
		return this.key;
	}
	public V getValue() {
		return this.value;
	}
	public void setValue(V value) {
		this.value=value;
	}
}
