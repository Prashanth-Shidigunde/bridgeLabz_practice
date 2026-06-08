package day13;
class Box<T>{
	T data;
	public Box(T data) {
		this.data=data;
	}
	public T get() {
		return data;
	}
}

public class Generics {
	public static void main(String[] args) {
		Box n=new Box(12);
		Box s=new Box("String");
		System.out.println(n.get()+""+s.get());
		
	}
}
