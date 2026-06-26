package day19;

import java.util.regex.*;

public class PatternTest {
	public static void main(String[] args) {
		String text="Hello123";
		Pattern p=Pattern.compile("\\d+");
		Matcher m=p.matcher(text);
		
		if(m.find()) {
			System.out.println("Found: "+m.group());
		}
	}

}
