package day15;

public class UC2 {

	public static void main(String[] args) {
		String s="Paranoids are not paranoid because they keep putting themselves deliberately into paranoid avoidable situations";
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
		freq.remove("avoidable");
		freq.display();
	}
	
}
