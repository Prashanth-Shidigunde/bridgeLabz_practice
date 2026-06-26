package day15;

import java.util.HashMap;

public class MyHashMap<K,V> {
	
	private HashNode<K,V>[] buckets;
	private int capacity;
	
	//constructor
	public MyHashMap(int capacity) {
		this.capacity=capacity;
		buckets=new HashNode[capacity];
	}
	
	//getBucket
	private int getBucket(K key) {
		return Math.abs(key.hashCode())%capacity;
	}
	
	//put key and values
	public void put(K key,V value) {
		int index=getBucket(key);
		
		HashNode<K,V> newNode=new HashNode<>(key,value);
		
		//Bucket is empty
		if(buckets[index]==null) {
			buckets[index]=newNode;
			return;
		}
		
		HashNode<K,V> temp=buckets[index];
		
		//check existingkey
		while(temp != null) {
			if(temp.getKey().equals(key)) {
				temp.setValue(value);
				return;
			}
			if(temp.next==null) {
				break;
			}
			temp=temp.next;
		}
		temp.next=newNode;
	}
	
	//get value by key
	public V get(K key) {
		int index=getBucket(key);
		
		HashNode<K,V> temp=buckets[index];
		
		while(temp!=null) {
			if(temp.getKey().equals(key)) {
				return temp.getValue();
			}
			temp=temp.next;
		}
		return null;
	}
	public void remove(K key) {
		int index=getBucket(key);
		HashNode<K, V> temp=buckets[index];
		HashNode<K, V> prev=null;
		while(temp!=null) {
			if(temp.getKey().equals(key)) {
				if(prev==null) {
					buckets[index]=temp.next;
				}
				else {
					prev.next=temp.next;
				}
				return;
			}
			prev=temp;
			temp=temp.next;
		}
	}
	public boolean containsKey(K key) {
		return get(key) !=null;
	}
	
	public int size() {
		int count=0;
		for(int i=0;i<capacity;i++) {
			HashNode<K,V> temp=buckets[i];
			while(temp!=null) {
				count++;
				temp=temp.next;
			}
		}
		return count;
	}
	public void display() {
		for(int i=0;i<capacity;i++) {
			HashNode<K, V> temp=buckets[i];
			while(temp!=null) {
				System.out.println(temp.getKey()+" : "+temp.getValue());
				temp=temp.next;
			}
		}
		
	}
}
