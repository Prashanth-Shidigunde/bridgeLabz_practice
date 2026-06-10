package day15;

public class MapUC1 {

	public static void main(String[] args) {
		String s="To be or not to be";
		String[] words=s.toLowerCase().split(" ");
		MyHashMap<String, Integer> freq=new MyHashMap<String, Integer>(10);
		for(String word:words) {
			Integer count=freq.get(word);
			if(count!=null) {
				freq.put(word,count+1);
			}
			else {
				freq.put(word, 1);
			}
		}
		freq.display();
	}

}
