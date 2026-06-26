package day15;

public class MainMap {

	public static void main(String[] args) {
		MyHashMap<Integer, String> map=new MyHashMap<Integer, String>(10);
		map.put(1, "prashanth");
		map.put(2, "sheshu");
		map.put(3, "sai");
		System.out.println(map.get(2));
		map.display();
		map.remove(2);
		map.display();
		System.out.println(map.containsKey(3));
		System.out.println(map.size());
	}

}
