package day14;

public class MyLinkedList<K> {
	INode head;
	INode tail;
	public MyLinkedList() {
		head=null;
		tail=null;
	}
	
	public void add(INode newNode) {
		if(this.tail==null) {
			this.tail=newNode;
		}
		if(this.head==null) {
			this.head=newNode;
		}
		else {
			INode temp=head;
			this.head=newNode;
			this.head.setNext(temp);
			
		}
	}
	public void traverse() {
		INode temp=head;
		while(temp!= null) {
			System.out.print(temp.getKey());
			if(temp.getNext()!=null) {
				System.out.print(" --> ");
			}
			temp=temp.getNext();
		}
	}
	public void remove(Object e) {
		if(head==null) {
			return;	
		}
		if(head.getKey().equals(e)) {
			head=head.getNext();
			
			if(head==null) {
				tail=null;
			}
			return;
		}
		INode temp=head;
		while(temp.getNext()!=null) {
			if(temp.getNext().getKey().equals(e)) {
				if(temp.getNext() == tail) {
				    tail = temp;
				}
				temp.setNext(temp.getNext().getNext());
				return;
			}
			temp=temp.getNext();
		}
	}
	public boolean search(Object e) {
		INode temp=head;
		while(temp!=null) {
			if(temp.getKey().equals(e)) {
				return true;
			}
			temp=temp.getNext();
		}
		return false;
	}
	public boolean isEmpty() {
		if(head==null) {
			return true;
		}
		return false;
	}
	public int size() {
		int size=0;
		INode temp=head;
		int count=0;
		while(temp!=null) {
			count++;
			temp=temp.getNext();
		}
		return count;
	}
	public void append(INode e) {
		if(tail==null) {
			head=e;
			tail=e;
			return;
		}
		tail.setNext(e);
		tail=tail.getNext();
	}
	public int index(Object e) {
		if(head==null) {
			return -1;
		}
		INode temp=head;
		int count=0;
		while(temp!=null) {
			if(temp.getKey().equals(e)) {
				return count;
			}
			count++;
			temp=temp.getNext();
		}
		
		return -1;
	}
	public void insert(int index,INode newNode) {
		if(head==null) {
			System.out.println("ListIndex out of bounds");
			return;
		}
		INode temp=head;
		if(index==0) {
			add(newNode);
			return;
		}
		int count=1;
		while(temp!=null) {
			if(index==count) {
				INode n =temp.getNext();
				temp.setNext(newNode);
				newNode.setNext(n);
				
				if(n==null) {
					tail=newNode;
					
				}
				return;
			}
			count++;	
			temp=temp.getNext();
		}
	}
	public Object pop() {
		
		if(head==null) {
			return null;
		}
		INode temp=head;
		head=head.getNext();
		return temp.getKey();
	}
	public void popLast() {
		if(head==null) {
			return;
		}
		if(head==tail) {
			head=null;
			tail=null;
			return;
			
		}
		INode temp = head;
		while(temp.getNext()!=tail) {
			temp=temp.getNext();
		}
		tail=temp;
		tail.setNext(null);
	}
	public void insertAfterElement(Object e,INode newNode) {
		if(head==null) {
			System.out.println("No Nodes is there");
		}
		INode temp=head;
		while(temp!=null) {
			if(temp.getKey().equals(e)) {
				INode wait=temp.getNext();
				temp.setNext(newNode);
				newNode.setNext(wait);
				return;
			}
			temp=temp.getNext();
		}
		return;
	}

}
